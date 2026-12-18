package com.meta.com_testyantra;

import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import org.springframework.stereotype.Component;

@Component
public class NotificationApplication {

    public static void main(String[] args) {
        System.out.println("--------------1.XML configuration--------------------");
        run(new ClassPathXmlApplicationContext("application-context.xml"));

        System.out.println("---------------2.Annotation based Configuration---------------");
        run(new AnnotationConfigApplicationContext(AppConfig.class));


        System.out.println("------------------Java @Bean configuration-------------------");
        run(new AnnotationConfigApplicationContext(BeanConfig.class));


    }
    private static void run(ConfigurableApplicationContext context){
        try(context){
            Notification notification=context.getBean(Notification.class);
            System.out.println(notification);
            notification.deliver();
        }


    }
}
