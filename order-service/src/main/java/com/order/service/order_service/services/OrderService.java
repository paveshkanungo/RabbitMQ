package com.order.service.order_service.services;

import com.order.service.order_service.OrderDetail;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class OrderService {
    public OrderDetail createOrder(){
        OrderDetail orderDetail = new OrderDetail();
        orderDetail.setOrderId(UUID.randomUUID().toString());
        orderDetail.setEmail("pavesh@gmail.com");
        orderDetail.setUserPhone("6263766569");
        orderDetail.setUserId("123");
        orderDetail.setCourseId(UUID.randomUUID().toString());
        // save this to database
        return orderDetail;
    }
}
