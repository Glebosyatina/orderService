package com.hhschool.webserver.service;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import com.hhschool.webserver.model.Order;
import com.hhschool.webserver.model.OrderRequestDto;
import com.hhschool.webserver.model.OrderResponseDto;
import org.springframework.stereotype.Service;

@Service
public class OrderServiceImpl implements OrderService{

  //храним заказы in-memory
  private Map<UUID, Order> ordersMap = new HashMap<>();

  @Override
  public Order createOrder(Order order) {
    ordersMap.put(order.getId(), order);
    return order;
  }

  @Override
  public Order getOrder(UUID order_id) {
    return ordersMap.getOrDefault(order_id,null);
  }

  @Override
  public List<Order> getOrders() {
    return ordersMap.values().stream().toList();
  }

  @Override
  public Order updateOrder(UUID order_id, Order order) {
    ordersMap.put(order_id, order);
    return order;
  }

  @Override
  public Order deleteOrder(UUID order_id) {
    Order deleted = ordersMap.get(order_id);
    ordersMap.remove(order_id);
    return deleted;
  }


  //методы для конвертации из доменной сущности в dto и обратно
  public Order fromRequestToOrder(OrderRequestDto orderRequestDto){
    Order order = new Order();
    order.setId(UUID.randomUUID());
    order.setCreated_at(LocalDate.now());
    order.setUser_id(orderRequestDto.user_id());
    order.setProduct(orderRequestDto.product());
    order.setPrice(orderRequestDto.price());
    return order;
  }

  public OrderResponseDto fromOrderToResponse(Order order){
    return new OrderResponseDto(order.getId(), order.getUser_id(), order.getProduct(), order.getPrice());
  }

}
