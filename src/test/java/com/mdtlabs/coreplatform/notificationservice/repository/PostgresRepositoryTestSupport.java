package com.mdtlabs.coreplatform.notificationservice.repository;

import org.springframework.boot.SpringBootConfiguration;
import org.springframework.boot.persistence.autoconfigure.EntityScan;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import org.testcontainers.postgresql.PostgreSQLContainer;

import com.mdtlabs.coreplatform.commonservice.common.model.entity.EmailTemplate;

/**
 * <p>
 * Base for repository integration tests that run against a real Postgres container. The tests run outside of any
 * transaction or persistence context, which is what a controller returning an entity sees once
 * {@code spring.jpa.open-in-view} is disabled and {@code hibernate.enable_lazy_load_no_trans} is not set.
 * </p>
 */
@DataJpaTest(properties = {"spring.jpa.open-in-view=false", "spring.jpa.hibernate.ddl-auto=none",
        "spring.sql.init.mode=always", "spring.sql.init.schema-locations=classpath:notification-template-schema.sql"})
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
@Transactional(propagation = Propagation.NOT_SUPPORTED)
abstract class PostgresRepositoryTestSupport {

    private static final String POSTGRES_IMAGE = "postgres:15";

    private static final PostgreSQLContainer POSTGRES = new PostgreSQLContainer(POSTGRES_IMAGE);

    static {
        POSTGRES.start();
    }

    @DynamicPropertySource
    static void datasourceProperties(DynamicPropertyRegistry registry) {
        registry.add("spring.datasource.url", POSTGRES::getJdbcUrl);
        registry.add("spring.datasource.username", POSTGRES::getUsername);
        registry.add("spring.datasource.password", POSTGRES::getPassword);
    }

    /**
     * Minimal Spring Boot configuration so that the whole application (Feign, scheduling, shedlock) is not started.
     */
    @SpringBootConfiguration
    @EntityScan(basePackageClasses = EmailTemplate.class)
    @EnableJpaRepositories(basePackageClasses = PostgresRepositoryTestSupport.class)
    static class TestConfiguration {
    }
}
