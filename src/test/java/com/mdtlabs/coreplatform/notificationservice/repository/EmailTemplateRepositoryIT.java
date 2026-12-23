package com.mdtlabs.coreplatform.notificationservice.repository;

import static org.junit.jupiter.api.Assertions.assertEquals;
import tools.jackson.databind.json.JsonMapper;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.hibernate.LazyInitializationException;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.support.TransactionTemplate;

import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;
import com.mdtlabs.coreplatform.commonservice.common.model.entity.EmailTemplate;
import com.mdtlabs.coreplatform.commonservice.common.model.entity.EmailTemplateValue;

import jakarta.persistence.EntityManager;

/**
 * <p>
 * Integration test (real Postgres, no open session in view) proving that the email template finder returns the
 * template together with its template values, so the entity can still be serialized by the controller.
 * </p>
 */
class EmailTemplateRepositoryIT extends PostgresRepositoryTestSupport {

    private static final String TYPE = "Forgot_Password";
    private static final String APP_TYPE = "SPICE";
    private static final String VALUES_FIELD = "emailTemplateValues";
    private static final String NAME_FIELD = "name";
    private static final String FIRST_VALUE = "name";
    private static final String SECOND_VALUE = "link";
    private static final int VALUE_COUNT = 2;

    @Autowired
    private EmailTemplateRepository emailTemplateRepository;

    @Autowired
    private TransactionTemplate transactionTemplate;

    @Autowired
    private EntityManager entityManager;

    private final ObjectMapper objectMapper = JsonMapper.builder().build();

    private Long templateId;

    @BeforeEach
    void seed() {
        templateId = transactionTemplate.execute(status -> {
            EmailTemplateValue first = new EmailTemplateValue();
            first.setName(FIRST_VALUE);
            EmailTemplateValue second = new EmailTemplateValue();
            second.setName(SECOND_VALUE);
            entityManager.persist(first);
            entityManager.persist(second);
            EmailTemplate template = new EmailTemplate();
            template.setType(TYPE);
            template.setAppType(APP_TYPE);
            template.setSubject("subject");
            template.setBody("body");
            template.setEmailTemplateValues(List.of(first, second));
            entityManager.persist(template);
            return template.getId();
        });
    }

    @AfterEach
    void cleanUp() {
        transactionTemplate.executeWithoutResult(status -> {
            entityManager.createNativeQuery("delete from email_template_value").executeUpdate();
            entityManager.createNativeQuery("delete from email_template").executeUpdate();
        });
    }

    @Test
    void getTemplateReturnsTemplateValuesWithoutOpenSession() throws Exception {
        EmailTemplate template = emailTemplateRepository.getTemplate(TYPE, APP_TYPE);

        assertNotNull(template);
        assertEquals(templateId, template.getId());
        // Serializing outside a session is what the controller does; a lazy collection would throw here.
        JsonNode json = objectMapper.readTree(objectMapper.writeValueAsString(template));
        JsonNode values = json.get(VALUES_FIELD);
        assertNotNull(values);
        assertEquals(VALUE_COUNT, values.size());
        Set<String> names = new HashSet<>();
        values.forEach(value -> names.add(value.get(NAME_FIELD).asString()));
        assertEquals(Set.of(FIRST_VALUE, SECOND_VALUE), names);
    }

    @Test
    void getTemplateReturnsNullForUnknownType() {
        assertNull(emailTemplateRepository.getTemplate("UNKNOWN", APP_TYPE));
    }

    @Test
    void plainFinderLeavesValuesLazyWhichProvesTheHarnessDetectsTheProblem() {
        EmailTemplate template = emailTemplateRepository.findById(templateId).orElseThrow();
        List<EmailTemplateValue> values = template.getEmailTemplateValues();

        assertThrows(LazyInitializationException.class, values::size);
        assertTrue(template.getId() > 0);
    }
}
