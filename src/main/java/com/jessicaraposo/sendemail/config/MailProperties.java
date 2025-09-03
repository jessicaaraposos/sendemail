package com.jessicaraposo.sendemail.config;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Component
@ConfigurationProperties(prefix = "mail")
public class MailProperties {
    // valor vindo de application.properties: mail.integracao=AWS | OCI
    private MailIntegration integracao;

    public MailIntegration getIntegracao() {
        return integracao;
    }

    public void setIntegracao(MailIntegration integracao) {
        this.integracao = integracao;
    }

}
