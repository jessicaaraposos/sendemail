package com.jessicaraposo.sendemail.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class EmailOciDTO {

    @NotBlank @Email @Size(max = 40)
    private String recipientEmail;  // E-mail destinatário

    @NotBlank @Size(max = 50)
    private String recipientName;   // Nome destinatário

    @NotBlank @Email @Size(max = 40)
    private String senderEmail;     // E-mail remetente

    @NotBlank @Size(max = 100)
    private String subject;         // Assunto

    @NotBlank @Size(max = 250)
    private String body;            // Conteúdo
}
