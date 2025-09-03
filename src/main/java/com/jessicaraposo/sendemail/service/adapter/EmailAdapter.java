package com.jessicaraposo.sendemail.service.adapter;

import com.jessicaraposo.sendemail.config.MailIntegration;
import com.jessicaraposo.sendemail.dto.EmailRequestDTO;

public interface EmailAdapter {
    MailIntegration supports();
    /** Adapta para o DTO específico, valida e retorna o objeto pronto. */
    Object adaptAndValidate(EmailRequestDTO request);
}
