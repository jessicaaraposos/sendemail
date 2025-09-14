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


public class EmailRequestDTO {

    @NotBlank @Email @Size(max = 120)
    private String recipientEmail;

    @NotBlank @Size(max = 120)
    private String recipientName;

    @NotBlank @Email @Size(max = 120)
    private String senderEmail;

    @NotBlank @Size(max = 256)
    private String subject;

    @NotBlank @Size(max = 2000)
    private String content;

    // --- Getters/Setters explícitos ---
    public String getRecipientEmail() { return recipientEmail; }
    public void setRecipientEmail(String recipientEmail) { this.recipientEmail = recipientEmail; }

    public String getRecipientName() { return recipientName; }
    public void setRecipientName(String recipientName) { this.recipientName = recipientName; }

    public String getSenderEmail() { return senderEmail; }
    public void setSenderEmail(String senderEmail) { this.senderEmail = senderEmail; }

    public String getSubject() { return subject; }
    public void setSubject(String subject) { this.subject = subject; }

    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }
}
