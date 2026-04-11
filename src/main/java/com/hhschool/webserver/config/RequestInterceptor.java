package com.hhschool.webserver.config;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.util.ContentCachingRequestWrapper;

import java.time.LocalDateTime;

@Component
public class RequestInterceptor implements HandlerInterceptor {

  private ThreadLocal<Long> threadLocalStartTime = new ThreadLocal<>();

  //перехватываем запрос как приходит
  @Override
  public boolean preHandle(HttpServletRequest req, HttpServletResponse resp, Object handler) throws Exception {
    try {
      threadLocalStartTime.set(System.currentTimeMillis());

      System.out.println("WE GET REQUEST " + "Time: " + LocalDateTime.now());
      System.out.println("Method Type: " + req.getMethod());
      System.out.println("Request URL: " + req.getRequestURI());

      // так просто прочитать не получится, так как тело запроса можно прочитать только один раз, и из за того
      //что интерцептор это делает первым spring mvc потом не может еще раз прочитать его и правильно обработать
      //поэтому создаем фильтр и обертку для чтения тела запроса
//      String body = req.getReader().lines().collect(Collectors.joining(System.lineSeparator()));
//      System.out.println("Request Body: " + body);

    } catch (Exception e) {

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

      //специальная обертка чтобы нормально залогировать тело запроса
      ContentCachingRequestWrapper cachingRequest = (ContentCachingRequestWrapper) req;
      byte[] body = cachingRequest.getContentAsByteArray();
      if (body.length > 0){
        String bodyString = new String(body, cachingRequest.getCharacterEncoding());
        System.out.println("Request body: " + bodyString);
      } else {
        System.out.println("Request body: empty");
      }

    } catch (Exception e) {
      e.printStackTrace();
    }
  }


  //после отдачи ответа клиенту (всех предыдущих интерцепторов)
  @Override
  public void afterCompletion(HttpServletRequest req, HttpServletResponse resp, Object handler, Exception exception) throws Exception {
    try {

      System.out.println("REQUEST COMPLETED");


      Long start = threadLocalStartTime.get();

      if (start != null) {
        long duration = System.currentTimeMillis() - start;
        System.out.println("Request duration process: " + duration + " ms");
      } else {
        System.out.println("Could get start time for this thread");
      }

      threadLocalStartTime.remove();

    } catch (Exception e) {

      e.printStackTrace();

    } finally {
      threadLocalStartTime.remove();
    }
  }

}
