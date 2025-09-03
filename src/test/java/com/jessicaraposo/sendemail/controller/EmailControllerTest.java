package com.jessicaraposo.sendemail.controller;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.TestPropertySource;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@TestPropertySource(properties = {
        "mail.integracao=AWS" // para este teste usamos AWS; (para OCI, troque aqui)
})
class EmailControllerTest {

    @Autowired
    MockMvc mvc;

    @Test
    @DisplayName("POST /v1/emails → 204 quando payload é válido")
    void deveRetornar204_quandoPayloadValido() throws Exception {
        String body = """
            {
              "recipientEmail": "destinatario@example.com",
              "recipientName": "Maria Destinataria",
              "senderEmail": "remetente@example.com",
              "subject": "Assunto de teste",
              "content": "Conteúdo de teste"
            }
            """;

        mvc.perform(post("/v1/emails")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(body))
                .andExpect(status().isNoContent())
                .andExpect(content().string("")); // 204 sem corpo
    }

    @Test
    @DisplayName("POST /v1/emails → 400 quando falta campo obrigatório (subject)")
    void deveRetornar400_quandoFaltaCampoObrigatorio() throws Exception {
        String bodySemSubject = """
            {
              "recipientEmail": "destinatario@example.com",
              "recipientName": "Maria Destinataria",
              "senderEmail": "remetente@example.com",
              "content": "Conteúdo"
            }
            """;

        mvc.perform(post("/v1/emails")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(bodySemSubject))
                .andExpect(status().isBadRequest())
                .andExpect(header().string("Content-Type", org.hamcrest.Matchers.containsString("application/json")));
    }

    @Test
    @DisplayName("POST /v1/emails (AWS) → 400 quando viola limite do provedor (recipient > 45)")
    void deveRetornar400_quandoViolaRegraDoProvedorAWS() throws Exception {
        String body = """
            {
              "recipientEmail": "aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa@example.com",
              "recipientName": "Nome",
              "senderEmail": "remetente@example.com",
              "subject": "Assunto",
              "content": "Conteúdo"
            }
            """;

        mvc.perform(post("/v1/emails")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(body))
                .andExpect(status().isBadRequest())
                .andExpect(header().string("Content-Type", org.hamcrest.Matchers.containsString("application/json")));
    }
}
