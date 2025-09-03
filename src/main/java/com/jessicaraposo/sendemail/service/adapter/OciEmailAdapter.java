package com.jessicaraposo.sendemail.service.adapter;

import com.jessicaraposo.sendemail.config.MailIntegration;
import com.jessicaraposo.sendemail.dto.EmailOciDTO;
import com.jessicaraposo.sendemail.dto.EmailRequestDTO;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.ConstraintViolationException;
import jakarta.validation.Validator;
import org.springframework.stereotype.Component;

import java.util.Set;

@Component
public class OciEmailAdapter implements EmailAdapter {

    private final Validator validator;

    public OciEmailAdapter(Validator validator) {
        this.validator = validator;
    }

    @Override
    public MailIntegration supports() { return MailIntegration.OCI; }

    @Override
    public Object adaptAndValidate(EmailRequestDTO req) {
        EmailOciDTO dto = new EmailOciDTO();
        dto.setRecipientEmail(req.getRecipientEmail());
        dto.setRecipientName(req.getRecipientName());
        dto.setSenderEmail(req.getSenderEmail());
        dto.setSubject(req.getSubject());
        dto.setBody(req.getContent());

        Set<ConstraintViolation<EmailOciDTO>> violations = validator.validate(dto);
        if (!violations.isEmpty()) {
            throw new ConstraintViolationException(violations);
        }
        return dto;
    }
}
