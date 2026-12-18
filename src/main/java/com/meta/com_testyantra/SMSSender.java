package com.meta.com_testyantra;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class SMSSender implements MessageSender{


    private final String from;

    public SMSSender(@Value("Qspider") String from) {
        this.from = from;
    }

    @Override
    public void send(String to) {
        System.out.println("Sending SMS to " + to);
    }

    @Override
    public String toString() {
        return "SMSSender{" +
                "from='" + from + '\'' +
                '}';
    }
}

