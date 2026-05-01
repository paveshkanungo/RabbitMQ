package com.notification.service.notification_service.functions;

import com.notification.service.notification_service.dto.OrderDetail;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.function.Function;

@Configuration
public class OrderNotificationFunctions {

    @Bean
    public Function<OrderDetail, String> orderEventReceiver(){
        return (orderDetail -> {
            System.out.println("Sending Notification to User");
            logicToSendEmailAndMessageToUser(orderDetail.getEmail(), orderDetail.getUserPhone());
            return "order notification sent to user";
        });
    }

    private void logicToSendEmailAndMessageToUser(String email, String userPhone) {
        System.out.println("Sending Email to " + email);
        System.out.println("Sending Phone to " + userPhone);
        System.out.println("Notification sent to User");
        System.out.println("----------------");
    }
}
