package com.meta.com_testyantra;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

@Configuration

public class BeanConfig {
    @Bean
    @Primary
    public MessageSender emailSender() {
        return new EmailSender("abc@gmail.com");
    }
    @Bean
    public MessageSender sendMessage(){
        return new SMSSender("navin");
    }
    @Bean
    public Notification notification(@Qualifier("emailSender") MessageSender sender){
        return new Notification(1,"Akash",sender);
    }


}
