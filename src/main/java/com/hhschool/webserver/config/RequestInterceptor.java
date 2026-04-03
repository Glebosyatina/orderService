package com.hhschool.webserver.config;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.ModelAndView;

@Component
public class RequestInterceptor implements HandlerInterceptor {

  private static long startTime = 0;

  //перехватываем запрос как приходит
  @Override
  public boolean preHandle(HttpServletRequest req, HttpServletResponse resp, Object handler) throws Exception {
    try {
      startTime = System.currentTimeMillis();
      System.out.println("WE GET REQUEST");
      System.out.println("Method Type: " + req.getMethod());
      System.out.println("Request URL: " + req.getRequestURI());
    }
    catch (Exception e) {
      e.printStackTrace();
      return false;
    }
    return true;
  }


  //после обработки запроса, но перед тем как отдать клиенту
  @Override
  public void postHandle(HttpServletRequest req, HttpServletResponse resp, Object handler, ModelAndView modelAndView) throws Exception {
    try {
      System.out.println("POST HANDLING");
    }
    catch (Exception e) {
      e.printStackTrace();
    }
  }


  //после отдачи ответа клиенту (всех предыдущих интерцепторов)
  @Override
  public void afterCompletion(HttpServletRequest req, HttpServletResponse resp, Object handler, Exception exception) throws Exception {
    try {
      System.out.println("REQUEST COMPLETED");
      long finish = System.currentTimeMillis();
      long duration = (finish - startTime);
      System.out.println("Request duration process: " + duration + " ms");
    }
    catch (Exception e) {
      e.printStackTrace();
    }
  }

}
