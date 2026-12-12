package com.LexMeta.sistema;

import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
public class SecurityFilter implements Filter {

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse res = (HttpServletResponse) response;
        HttpSession session = req.getSession(false);

        String requestURI = req.getRequestURI();

        boolean rotaPublica = requestURI.equals("/")
                || requestURI.equals("/login")
                || requestURI.startsWith("/css/")
                || requestURI.startsWith("/js/")
                || requestURI.startsWith("/imagens/")
                || requestURI.startsWith("/uploads/");

        if (session == null || session.getAttribute("usuarioLogado") == null) {
            if (!rotaPublica) {
                res.sendRedirect("/");
                return;
            }
        }

        chain.doFilter(request, response);
    }
}