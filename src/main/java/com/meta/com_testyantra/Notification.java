package com.meta.com_testyantra;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Notification {

    private final int id;

    private final String recipient;

    private final MessageSender sender;
    @Autowired
    public Notification(@Value("1") int id,@Value("Akash") String recipient,@Qualifier("SendMessage") MessageSender sender) {

        this.id = id;
        this.recipient = recipient;
        this.sender = sender;
    }

    public void deliver(){
        sender.send(recipient);
    }
    @PostConstruct
    public void init(){
        System.out.println("Notification bean is initialized"+id+" "+recipient+" "+recipient);
    }
    @PreDestroy
    public void destroy(){
        System.out.println("Notification bean is destroyed"+id);
    }

    @Override
    public String toString() {
        return "Notification{" +
                "id=" + id +
                ", recipient='" + recipient + '\'' +
                ", sender=" + sender +
                '}';
    }


}
