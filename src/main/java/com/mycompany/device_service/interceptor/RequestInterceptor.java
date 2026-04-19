package com.mycompany.device_service.interceptor;

import com.mycompany.device_service.RequireRoles;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.web.method.HandlerMethod;
import org.springframework.web.servlet.HandlerInterceptor;

@Slf4j
@Component
public class RequestInterceptor implements HandlerInterceptor {
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
                log.info("interceptor called!!!");
                if (!(handler instanceof HandlerMethod)) {
                    return true;
                }

                HandlerMethod handlerMethod = (HandlerMethod) handler;

                // 1. Get annotation from method
                RequireRoles methodAnnotation =
                        handlerMethod.getMethodAnnotation(RequireRoles.class);

                // 2. Get annotation from class (fallback)
                RequireRoles classAnnotation =
                        handlerMethod.getBeanType().getAnnotation(RequireRoles.class);

                RequireRoles rolesAnnotation =
                        methodAnnotation != null ? methodAnnotation : classAnnotation;

                if (rolesAnnotation == null) {
                    return true; // no restriction
                }

                // 3. Extract user role (example: from header or token)
                String userRole = request.getHeader("ROLE");

                // 4. Check role
                for (String role : rolesAnnotation.value()) {
                    if (role.equals(userRole)) {
                        return true;
                    }
                }

                response.setStatus(HttpServletResponse.SC_FORBIDDEN);
                response.getWriter().write("Access Denied");
            log.info("interceptor finished working.");
            return false;
    }

}
