package com.meta.com_testyantra;

import org.springframework.beans.factory.annotation.Value;

public class EmailSender implements MessageSender{

    private final String from;


    public EmailSender(@Value("noreply@Testyantra.com") String from) {
        this.from = from;
    }

    @Override
    public void send(String to) {

        System.out.println("Sending email from " + from + " to " + to);

    }

    @Override
    public String toString() {
        return "EmailSender{" +
                "from='" + from + '\'' +
                '}';
    }


}

