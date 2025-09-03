package com.jessicaraposo.sendemail.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class EmailAwsDTO {

    @NotBlank @Email @Size(max = 45)
    private String recipient;       // E-mail destinatário

    @NotBlank @Size(max = 60)
    private String recipientName;   // Nome destinatário

    @NotBlank @Email @Size(max = 45)
    private String sender;          // E-mail remetente

    @NotBlank @Size(max = 120)
    private String subject;         // Assunto

    @NotBlank @Size(max = 256)
    private String content;         // Conteúdo
}
