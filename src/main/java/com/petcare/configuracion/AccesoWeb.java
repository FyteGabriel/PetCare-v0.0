package com.petcare.configuracion;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class AccesoWeb implements WebMvcConfigurer {
    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(
                        new HandlerInterceptor() {
                            @Override
                            public boolean preHandle(
                                    HttpServletRequest request,
                                    HttpServletResponse response,
                                    Object handler)
                                    throws Exception {
                                var session = request.getSession(false);
                                String rol =
                                        session == null
                                                ? null
                                                : (String) session.getAttribute("rol");
                                String ruta =
                                        request.getRequestURI()
                                                .substring(request.getContextPath().length());
                                if (rol == null) {
                                    response.sendRedirect(request.getContextPath() + "/login");
                                    return false;
                                }
                                if ("CLIENTE".equals(rol)
                                        && !ruta.equals("/publicidad")
                                        && !ruta.equals("/contacto")
                                        && !ruta.equals("/mi-cuenta")
                                        && !ruta.equals("/logout")) {
                                    response.sendRedirect(request.getContextPath() + "/mi-cuenta");
                                    return false;
                                }
                                return true;
                            }
                        })
                .addPathPatterns("/**")
                .excludePathPatterns(
                        "/",
                        "/inicio",
                        "/login",
                        "/error",
                        "/css/**",
                        "/js/**",
                        "/images/**",
                        "/vendor/**",
                        "/favicon.ico");
    }
}
