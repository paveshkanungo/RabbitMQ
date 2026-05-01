package com.notification.service.notification_service.functions;

import com.notification.service.notification_service.dto.OrderInformation;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.function.Function;
import java.util.function.Supplier;

@Configuration
public class NotificationService {
    //test:
    @Bean
    public Supplier<String> testing(){
        return ()->"This is testing";
    }

    @Bean
    public Function<String, String> sayHello(){
        return (message)->"Hello, how are you? " + message;
    }

    @Bean
    public Function<OrderInformation, String> orderNotification(){
        //logic to send notification
        return orderInformation -> {
            System.out.println("Notification Send...");
            System.out.println("-------OrderInformation-------");
            System.out.println(orderInformation.getOrderId());
            System.out.println(orderInformation.getPrice());
            System.out.println(orderInformation.getCreatedAt());
            System.out.println(orderInformation.getUserPhone());
            return orderInformation.getOrderId();
        };
    }
}
