package com.jessicaraposo.sendemail.service.adapter;

import com.jessicaraposo.sendemail.config.MailIntegration;
import com.jessicaraposo.sendemail.dto.EmailAwsDTO;
import com.jessicaraposo.sendemail.dto.EmailRequestDTO;
import jakarta.validation.ConstraintViolationException;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AwsEmailAdapterTest {

    private Validator validator;
    private AwsEmailAdapter adapter;

    @BeforeEach
    void setup() {
        validator = Validation.buildDefaultValidatorFactory().getValidator();
        adapter = new AwsEmailAdapter(validator);
    }

    private EmailRequestDTO base() {
        EmailRequestDTO r = new EmailRequestDTO();
        r.setRecipientEmail("destinatario@example.com"); // será mapeado para 'recipient'
        r.setRecipientName("Maria Destinataria");
        r.setSenderEmail("remetente@example.com");       // será mapeado para 'sender'
        r.setSubject("Assunto");
        r.setContent("Conteúdo");
        return r;
    }

    @Test
    @DisplayName("supports() = AWS")
    void supports_aws() {
        assertEquals(MailIntegration.AWS, adapter.supports());
    }

    @Test
    @DisplayName("adaptAndValidate() → retorna EmailAwsDTO válido")
    void adapt_valido() {
        Object out = adapter.adaptAndValidate(base());
        assertInstanceOf(EmailAwsDTO.class, out);
        EmailAwsDTO aws = (EmailAwsDTO) out;
        assertEquals("destinatario@example.com", aws.getRecipient());
        assertEquals("Maria Destinataria", aws.getRecipientName());
        assertEquals("remetente@example.com", aws.getSender());
        assertEquals("Assunto", aws.getSubject());
        assertEquals("Conteúdo", aws.getContent());
    }

    @Test
    @DisplayName("adaptAndValidate() → lança ConstraintViolation quando recipient > 45")
    void adapt_invalido_tamanhoRecipient() {
        EmailRequestDTO r = base();
        r.setRecipientEmail("a".repeat(60) + "@x.com"); // bem maior que 45
        assertThrows(ConstraintViolationException.class, () -> adapter.adaptAndValidate(r));
    }
}
