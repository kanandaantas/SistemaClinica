package com.clinica.config;

import com.clinica.controller.medico.AuthController;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.servlet.HandlerInterceptor;

public class MedicoAuthInterceptor implements HandlerInterceptor {

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler)
            throws Exception {
        Object medico = request.getSession().getAttribute(AuthController.SESSION_KEY);
        if (medico == null) {
            response.sendRedirect(request.getContextPath() + "/medico/login");
            return false;
        }
        return true;
    }
}
