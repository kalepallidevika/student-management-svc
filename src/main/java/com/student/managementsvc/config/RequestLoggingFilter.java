package com.student.managementsvc.config;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import lombok.extern.slf4j.Slf4j;

import java.io.IOException;

@Slf4j
@Component
public class RequestLoggingFilter extends OncePerRequestFilter {

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain)
            throws ServletException, IOException {

        long start = System.currentTimeMillis();

        String uri = request.getRequestURI();
        String method = request.getMethod();
        String query = request.getQueryString();

        log.info("➡️  Incoming Request: {} {}{}", method, uri,
                query != null ? "?" + query : "");

        filterChain.doFilter(request, response);

        long end = System.currentTimeMillis();
        long timeTaken = end - start;

        log.info("⬅️  Completed Request: {} {} in {} ms", method, uri, timeTaken);
    }
}
