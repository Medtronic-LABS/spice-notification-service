package com.mdtlabs.coreplatform.notificationservice.repository;

import static org.junit.jupiter.api.Assertions.assertEquals;
import tools.jackson.databind.json.JsonMapper;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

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
import com.mdtlabs.coreplatform.commonservice.common.model.entity.SMSTemplate;
import com.mdtlabs.coreplatform.commonservice.common.model.entity.SMSTemplateValues;

import jakarta.persistence.EntityManager;

/**
 * <p>
 * Integration test (real Postgres, no open session in view) proving that the SMS template finders return the
 * template together with its template values, so the entity can still be serialized by the controller.
 * </p>
 */
class SmsTemplateRepositoryIT extends PostgresRepositoryTestSupport {

    private static final String TYPE = "FORGOT_PASSWORD";
    private static final String VALUES_FIELD = "smsTemplateValues";
    private static final String KEY_FIELD = "key";
    private static final String FIRST_KEY = "name";
    private static final String SECOND_KEY = "url";
    private static final int VALUE_COUNT = 2;

    @Autowired
    private SmsTemplateRepository smsTemplateRepository;

    @Autowired
    private TransactionTemplate transactionTemplate;

    @Autowired
    private EntityManager entityManager;

    private final ObjectMapper objectMapper = JsonMapper.builder().build();

    private Long templateId;

    @BeforeEach
    void seed() {
        templateId = transactionTemplate.execute(status -> {
            SMSTemplateValues first = new SMSTemplateValues();
            first.setKey(FIRST_KEY);
            SMSTemplateValues second = new SMSTemplateValues();
            second.setKey(SECOND_KEY);
            entityManager.persist(first);
            entityManager.persist(second);
            SMSTemplate template = new SMSTemplate();
            template.setType(TYPE);
            template.setBody("body");
            template.setSmsTemplateValues(List.of(first, second));
            entityManager.persist(template);
            return template.getId();
        });
    }

    @AfterEach
    void cleanUp() {
        transactionTemplate.executeWithoutResult(status -> {
            entityManager.createNativeQuery("delete from sms_template_values").executeUpdate();
            entityManager.createNativeQuery("delete from sms_template").executeUpdate();
        });
    }

    @Test
    void findByTypeReturnsTemplateValuesWithoutOpenSession() throws Exception {
        SMSTemplate template = smsTemplateRepository.findByTypeAndIsActiveTrueAndIsDeletedFalse(TYPE);

        assertNotNull(template);
        assertEquals(templateId, template.getId());
        assertValuesSerialized(template);
    }

    @Test
    void findByTypeReturnsNullForUnknownType() {
        assertNull(smsTemplateRepository.findByTypeAndIsActiveTrueAndIsDeletedFalse("UNKNOWN"));
    }

    @Test
    void getSmsTemplatesReturnsTemplateValuesWithoutOpenSession() throws Exception {
        List<SMSTemplate> templates = smsTemplateRepository.getSMSTemplates(List.of(TYPE));

        assertEquals(1, templates.size());
        assertValuesSerialized(templates.get(0));
    }

    @Test
    void plainFinderLeavesValuesLazyWhichProvesTheHarnessDetectsTheProblem() {
        SMSTemplate template = smsTemplateRepository.findById(templateId).orElseThrow();
        List<SMSTemplateValues> values = template.getSmsTemplateValues();

        assertThrows(LazyInitializationException.class, values::size);
    }

    private void assertValuesSerialized(SMSTemplate template) throws Exception {
        // Serializing outside a session is what the controller does; a lazy collection would throw here.
        JsonNode values = objectMapper.readTree(objectMapper.writeValueAsString(template)).get(VALUES_FIELD);
        assertNotNull(values);
        assertEquals(VALUE_COUNT, values.size());
        Set<String> keys = new HashSet<>();
        values.forEach(value -> keys.add(value.get(KEY_FIELD).asString()));
        assertEquals(Set.of(FIRST_KEY, SECOND_KEY), keys);
    }
}
