package com.hhschool.webserver.service;

import com.hhschool.webserver.model.Order;
import com.hhschool.webserver.model.OrderRequestDto;
import com.hhschool.webserver.model.OrderResponseDto;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

public interface OrderService {
  Order createOrder(Order order);
  Order getOrder(UUID order_id);
  List<Order> getOrders();
  Order updateOrder(UUID order_id, Order order);
  Order deleteOrder(UUID order_id);

  Order fromRequestToOrder(OrderRequestDto orderRequestDto);
  OrderResponseDto fromOrderToResponse(Order order);
}
