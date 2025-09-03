package com.jessicaraposo.sendemail.service.adapter;

import com.jessicaraposo.sendemail.config.MailIntegration;
import com.jessicaraposo.sendemail.dto.EmailAwsDTO;
import com.jessicaraposo.sendemail.dto.EmailRequestDTO;
import jakarta.validation.Validator;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.ConstraintViolationException;
import org.springframework.stereotype.Component;

import java.util.Set;

@Component
public class AwsEmailAdapter implements EmailAdapter {

    private final Validator validator;

    public AwsEmailAdapter(Validator validator) {
        this.validator = validator;
    }

    @Override
    public MailIntegration supports() { return MailIntegration.AWS; }

    @Override
    public Object adaptAndValidate(EmailRequestDTO req) {
        EmailAwsDTO dto = new EmailAwsDTO();
        dto.setRecipient(req.getRecipientEmail());
        dto.setRecipientName(req.getRecipientName());
        dto.setSender(req.getSenderEmail());
        dto.setSubject(req.getSubject());
        dto.setContent(req.getContent());

        Set<ConstraintViolation<EmailAwsDTO>> violations = validator.validate(dto);
        if (!violations.isEmpty()) {
            throw new ConstraintViolationException(violations);
        }
        return dto;
    }
}
