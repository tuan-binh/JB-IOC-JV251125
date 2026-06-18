package com.example.apigateway;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.Ordered;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
public class GatewayFilter extends OncePerRequestFilter implements Ordered {

    private final Logger log = LoggerFactory.getLogger(GatewayFilter.class);

    @Override
    public int getOrder() {
        return -1; // độ ưu tiên
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        // tiền xử lý
        log.info("[Pre Filter] Tiền xử lý dữ liệu");

        filterChain.doFilter(request, response);

        // hậu xử lý
        log.info("[Post Filter] Hậu xử lý dữ liệu");
    }
}
