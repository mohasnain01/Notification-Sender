package com.meta.com_testyantra;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class WhatappSender  implements MessageSender{

    private final String form;

    public WhatappSender(@Value("TestYantra") String form){
        this.form = form;
    }


    @Override
    public void send(String to) {
        System.out.println("Whatapp Sender from "+form+"to"+to);
    }

    @Override
    public String toString() {
        return "WhatappSender{" +
                "form='" + form + '\'' +
                '}';
    }
}

