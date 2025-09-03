package com.jessicaraposo.sendemail.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

/**
 * DTO recebido no Controller (única forma de entrada).
 * Limites "neutros". Os limites específicos de cada provedor
 * são validados após a adaptação (Strategy).
 */

@Data
public class EmailRequestDTO {

    @NotBlank @Email @Size(max = 120) // limite neutro; provedor específico valida depois
    private String recipientEmail;

    @NotBlank @Size(max = 120)
    private String recipientName;

    @NotBlank @Email @Size(max = 120)
    private String senderEmail;

    @NotBlank @Size(max = 256)
    private String subject;

    @NotBlank @Size(max = 2000)
    private String content;
}
