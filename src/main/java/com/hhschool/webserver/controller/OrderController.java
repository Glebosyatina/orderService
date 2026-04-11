package com.hhschool.webserver.controller;

import com.hhschool.webserver.model.Order;
import com.hhschool.webserver.model.OrderRequestDto;
import com.hhschool.webserver.model.OrderResponseDto;
import com.hhschool.webserver.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api")
public class OrderController {

  //инжектим сервисный слой, тут руками, но можно через @Autowired через конструктор или прямо над полем, но над полем как понял лучше не делать
  private final OrderService orderService;

  @Autowired
  public OrderController(OrderService orderService){
    this.orderService = orderService;
  }

  //все заказы
  @GetMapping("/orders")
  public ResponseEntity<?> getOrders(){
    List<Order> orderList = orderService.getOrders();

    //конвертация List Order -> List OrderResponseDto
    List<OrderResponseDto>  resultList = orderList.stream()
        .map(order -> orderService.fromOrderToResponse(order))
        .toList();

    return ResponseEntity.ok(resultList);
  }

  //конкретный заказ
  @GetMapping("/orders/{id}")
  public ResponseEntity getOrder(@PathVariable(name = "id") UUID uuid){
    Order order = orderService.getOrder(uuid);
    if (order == null){
      return ResponseEntity.notFound().build();
    }
    return ResponseEntity.ok(orderService.fromOrderToResponse(order));
  }

  //создаем заказ
  //конвертируем тело запроса dto request в order и обратно в dto response
  @PostMapping("/orders")
  public ResponseEntity createOrder(@RequestBody OrderRequestDto orderRequestDto){
    Order order = orderService.fromRequestToOrder(orderRequestDto);
    Order createdOrder = orderService.createOrder(order);
    return ResponseEntity.ok(orderService.fromOrderToResponse(createdOrder));
  }

  //обновляем заказ
  @PutMapping("/orders/{id}")
  public ResponseEntity updateOrder(@PathVariable(name = "id") UUID uuid, @RequestBody OrderRequestDto orderRequestDto){
    Order order = orderService.fromRequestToOrder(orderRequestDto);
    Order newOrder = orderService.updateOrder(uuid, order);
    return ResponseEntity.ok(orderService.fromOrderToResponse(newOrder));
  }

  //удаляем заказ
  @DeleteMapping("/orders/{id}")
  public ResponseEntity deleteOrder(@PathVariable(name = "id") UUID uuid){
    Order deleted = orderService.deleteOrder(uuid);
    if (deleted == null){
      return ResponseEntity.notFound().build();
    }
    return ResponseEntity.ok(orderService.fromOrderToResponse(deleted));
  }

}
