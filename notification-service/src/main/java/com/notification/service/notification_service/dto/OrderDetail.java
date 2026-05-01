package com.notification.service.notification_service.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class OrderDetail {
    private String orderId;
    private String email;
    private String userId;
    private String userPhone;
    private String courseId;
    private boolean orderPaymentStatus=false;
    private boolean orderStatus=false;
}
