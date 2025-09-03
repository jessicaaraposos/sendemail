package com.jessicaraposo.sendemail.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.ObjectWriter;
import com.jessicaraposo.sendemail.dto.EmailRequestDTO;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.context.TestPropertySource;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;

@SpringBootTest
@TestPropertySource(properties = { "mail.integracao=AWS" })
class EmailServiceTest {

    @Autowired
    EmailService service;

    @MockBean
    ObjectMapper objectMapper;

    private EmailRequestDTO valido() {
        var dto = new EmailRequestDTO();
        dto.setRecipientEmail("destinatario@example.com");
        dto.setRecipientName("Maria");
        dto.setSenderEmail("remetente@example.com");
        dto.setSubject("Assunto");
        dto.setContent("Conteúdo");
        return dto;
    }

    @Test
    @DisplayName("process() → OK quando serialização funciona")
    void process_ok() throws Exception {
        // Mock da cadeia: ObjectMapper -> ObjectWriter
        ObjectWriter writer = Mockito.mock(ObjectWriter.class);
        Mockito.when(objectMapper.writerWithDefaultPrettyPrinter()).thenReturn(writer);
        Mockito.when(writer.writeValueAsString(Mockito.any())).thenReturn("{\"ok\":true}");

        org.junit.jupiter.api.Assertions.assertDoesNotThrow(() -> service.process(valido()));
    }

    @Test
    @DisplayName("process() → lança RuntimeException quando falha serialização (simula 500)")
    void process_erroSerializacao() throws Exception {
        ObjectWriter writer = Mockito.mock(ObjectWriter.class);
        Mockito.when(objectMapper.writerWithDefaultPrettyPrinter()).thenReturn(writer);
        Mockito.when(writer.writeValueAsString(Mockito.any()))
                .thenThrow(new JsonProcessingException("boom") {});

        org.junit.jupiter.api.Assertions.assertThrows(RuntimeException.class,
                () -> service.process(valido()));
    }
}
