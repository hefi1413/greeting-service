package br.com.erudio.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.cloud.context.config.annotation.RefreshScope;

@ConfigurationProperties("greeting-service")
@RefreshScope
public class GreetingConfiguration{
    private String greeting;
    private String defaultValue;
    
    public GreetingConfiguration() {};


    public void setGreeting( String value) {
        this.greeting = value;
    }

    public String getGreeting() {
        return this.greeting;
    }

    public void setDefaultValue( String value) {
        this.defaultValue = value;
    }

    public String getDefaultValue() {
        return this.defaultValue;
    }

}