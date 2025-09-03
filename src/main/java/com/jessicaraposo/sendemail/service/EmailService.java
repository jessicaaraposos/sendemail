package com.jessicaraposo.sendemail.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.jessicaraposo.sendemail.config.MailIntegration;
import com.jessicaraposo.sendemail.config.MailProperties;
import com.jessicaraposo.sendemail.dto.EmailRequestDTO;
import com.jessicaraposo.sendemail.service.adapter.EmailAdapter;
import com.jessicaraposo.sendemail.service.exception.InvalidIntegrationException;
import org.springframework.stereotype.Service;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;

@Service
public class EmailService {

    private final MailProperties props;
    private final ObjectMapper objectMapper;
    private final Map<MailIntegration, EmailAdapter> registry = new EnumMap<>(MailIntegration.class);

    public EmailService(MailProperties props, ObjectMapper objectMapper, List<EmailAdapter> adapters) {
        this.props = props;
        this.objectMapper = objectMapper;
        adapters.forEach(a -> registry.put(a.supports(), a));
    }

    public void process(EmailRequestDTO request) {
        MailIntegration integration = props.getIntegracao();
        EmailAdapter adapter = registry.get(integration);
        if (adapter == null) {
            throw new InvalidIntegrationException("mail.integracao inválido: " + integration);
        }

        // Adapta para o DTO específico e valida
        Object providerDto = adapter.adaptAndValidate(request);

        // Serializa e imprime no console (simula o envio)
        try {
            String json = objectMapper
                    .writerWithDefaultPrettyPrinter()
                    .writeValueAsString(providerDto);

            System.out.printf("E-mail pronto para envio (%s):%n%s%n", integration, json);

        } catch (JsonProcessingException e) {
            throw new RuntimeException("Falha ao serializar DTO do provedor", e);
        }
    }
}
