package com.peter.degisnpattern.campus_princh_runner.filter;

import com.peter.degisnpattern.campus_princh_runner.entity.User;
import com.peter.degisnpattern.campus_princh_runner.utils.JwtUtil;
import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
public class MyFilter implements Filter {
    private final JwtUtil jwtUtil;

    MyFilter(JwtUtil jwtUtil) {
        this.jwtUtil = jwtUtil;
    }

    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
        Filter.super.init(filterConfig);
    }

    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, ServletException {
        HttpServletRequest req = (HttpServletRequest) servletRequest;
        HttpServletResponse res = (HttpServletResponse) servletResponse;

        if ("OPTIONS".equalsIgnoreCase(req.getMethod())) {
            // 允许 OPTIONS 请求直接通过
            filterChain.doFilter(req, res);
            return;
        }

        final String uri = req.getRequestURI();
        if (uri.startsWith("/auth")) {
            filterChain.doFilter(servletRequest, servletResponse);
            return;
        }

        System.out.println("拦截到请求：" + uri);
        String authorization = req.getHeader("Authorization");
        if (authorization == null) {
            unAuthorized(req.getRequestURI(), res, "没有访问令牌token");
            return;
        }
        String[] authPair = authorization.split(" ");
        if (!"Bearer".equals(authPair[0])) {
            unAuthorized(req.getRequestURI(), res, "token格式不合法");
            return;
        }
        User user = this.jwtUtil.parseToken(authPair[1], "data", User.class);
        if (user == null) {
            unAuthorized(req.getRequestURI(), res);
            return;
        }
        System.out.println("请求：" + req.getRequestURL() + "允许放行");
        filterChain.doFilter(servletRequest, servletResponse);
    }

    @Override
    public void destroy() {
        Filter.super.destroy();
    }

    private void unAuthorized(String url,  HttpServletResponse res) throws IOException {
        System.out.println("请求" + url + "被拦截：token校验失败");
        res.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
        res.setContentType("application/json;charset=UTF-8");
        res.getWriter().write("{\"code\": 401, \"message\": \"token校验失败\"}");
    }

    private void unAuthorized(String url,  HttpServletResponse res, String message) throws IOException {
        System.out.println("请求" + url + "被拦截：" + message);
        res.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
        res.setContentType("application/json;charset=UTF-8");
        res.getWriter().write("{\"code\": 401, \"message\": \"" + message + "\"}");
    }
}
