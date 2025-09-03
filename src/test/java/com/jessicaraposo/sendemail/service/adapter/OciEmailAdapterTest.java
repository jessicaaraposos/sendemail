package com.jessicaraposo.sendemail.service.adapter;

import com.jessicaraposo.sendemail.config.MailIntegration;
import com.jessicaraposo.sendemail.dto.EmailOciDTO;
import com.jessicaraposo.sendemail.dto.EmailRequestDTO;
import jakarta.validation.ConstraintViolationException;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class OciEmailAdapterTest {

    private Validator validator;
    private OciEmailAdapter adapter;

    @BeforeEach
    void setup() {
        validator = Validation.buildDefaultValidatorFactory().getValidator();
        adapter = new OciEmailAdapter(validator);
    }

    private EmailRequestDTO base() {
        EmailRequestDTO r = new EmailRequestDTO();
        r.setRecipientEmail("pessoa@example.com"); // vai para recipientEmail
        r.setRecipientName("Nome OCI");
        r.setSenderEmail("remetente@example.com"); // vai para senderEmail
        r.setSubject("Assunto");
        r.setContent("Conteúdo"); // vai para body
        return r;
    }

    @Test
    @DisplayName("supports() = OCI")
    void supports_oci() {
        assertEquals(MailIntegration.OCI, adapter.supports());
    }

    @Test
    @DisplayName("adaptAndValidate() → retorna EmailOciDTO válido")
    void adapt_valido() {
        Object out = adapter.adaptAndValidate(base());
        assertInstanceOf(EmailOciDTO.class, out);
        EmailOciDTO oci = (EmailOciDTO) out;
        assertEquals("pessoa@example.com", oci.getRecipientEmail());
        assertEquals("Nome OCI", oci.getRecipientName());
        assertEquals("remetente@example.com", oci.getSenderEmail());
        assertEquals("Assunto", oci.getSubject());
        assertEquals("Conteúdo", oci.getBody());
    }

    @Test
    @DisplayName("adaptAndValidate() → lança ConstraintViolation quando subject > 100 ou body > 250")
    void adapt_invalido_limitesProvedor() {
        EmailRequestDTO r = base();
        r.setSubject("S".repeat(101)); // > 100
        r.setContent("X".repeat(251)); // > 250 (vira body)
        assertThrows(ConstraintViolationException.class, () -> adapter.adaptAndValidate(r));
    }
}
