package com.elias.springboot.calendar.interceptor.springboot_calender.interceptors;

import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import org.jspecify.annotations.Nullable;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.ModelAndView;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import tools.jackson.databind.ObjectMapper;

@Component
public class CalendarInterceptor implements HandlerInterceptor {

    @Value("${config.calendar.open}")
    private Integer open;

    @Value("${config.calendar.close}")
    private Integer close;

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler)
            throws Exception {

        Calendar calendar = Calendar.getInstance();
        int hour = calendar.get(Calendar.HOUR_OF_DAY);

        if (hour >= open && hour <= close) {

            StringBuilder message = new StringBuilder("Bienvenidos al horario de atencion a cliente: ");
            message.append(open + ":00 - ");
            message.append(close + ":00");

            request.setAttribute("message", message.toString());

            return true;
        } else {

            ObjectMapper mapper = new ObjectMapper();
            Map<String, Object> dataFalse = new HashMap<>();
            StringBuilder messageFalse = new StringBuilder(
                    "Fuera del horario de atencion. Contactanos en el siguiente horario: ");
            messageFalse.append(open + ":00 - ");
            messageFalse.append(close + ":00");

            dataFalse.put("message", messageFalse.toString());
            dataFalse.put("date", new Date());
            response.setContentType("aplication/json");
            response.setStatus(401);
            response.getWriter().write(mapper.writeValueAsString(dataFalse));

            return false;
        }

    }

    @Override
    public void postHandle(HttpServletRequest request, HttpServletResponse response, Object handler,
            @Nullable ModelAndView modelAndView) throws Exception {
    }

}
