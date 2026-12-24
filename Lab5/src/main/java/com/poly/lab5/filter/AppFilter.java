package com.poly.lab5.filter;

import com.poly.lab5.dao.LogDAO;
import com.poly.lab5.dao.LogDAOImpl;
import com.poly.lab5.entity.Log;
import com.poly.lab5.entity.User;

import javax.servlet.Filter;
import javax.servlet.FilterChain;
import javax.servlet.FilterConfig;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.util.Date;

@WebFilter("/*")
public class AppFilter implements Filter {
    private final LogDAO logDAO = new LogDAOImpl();

    @Override
    public void init(FilterConfig filterConfig) throws ServletException {}

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {
        request.setCharacterEncoding("UTF-8");
        response.setCharacterEncoding("UTF-8");

        if (request instanceof HttpServletRequest) {
            HttpServletRequest req = (HttpServletRequest) request;
            HttpSession session = req.getSession(false);
            if (session != null) {
                Object userObj = session.getAttribute("user");
                if (userObj instanceof User) {
                    User user = (User) userObj;
                    try {
                        logDAO.create(new Log(req.getRequestURI(), new Date(), user.getId()));
                    } catch (Exception e) {
                        System.err.println("AppFilter log error: " + e.getMessage());
                    }
                }
            }
        }

        chain.doFilter(request, response);
    }

    @Override
    public void destroy() {}
}
