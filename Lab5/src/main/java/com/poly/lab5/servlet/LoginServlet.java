package com.poly.lab5.servlet;

import com.poly.lab5.dao.UserDAO;
import com.poly.lab5.dao.UserDAOImpl;
import com.poly.lab5.entity.User;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

@WebServlet({"/login", "/logout"})
public class LoginServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private final UserDAO userDAO = new UserDAOImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        if (req.getServletPath().equals("/logout")) {
            HttpSession session = req.getSession(false);
            if (session != null) {
                session.removeAttribute("user"); 
            }
            resp.sendRedirect(req.getContextPath() + "/login");
            return;
        }
        req.getRequestDispatcher("/views/login.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String username = req.getParameter("username");
        String password = req.getParameter("password");

        User user = userDAO.findById(username);
        if (user == null) {
            req.setAttribute("message", "Sai username!");
            req.setAttribute("success", false);
        } else if (password == null || !password.equals(user.getPassword())) {
            req.setAttribute("message", "Sai password!");
            req.setAttribute("success", false);
        } else {
            req.getSession().setAttribute("user", user);
            req.setAttribute("message", "Đăng nhập thành công!");
            req.setAttribute("success", true);
        }

        req.setAttribute("username", username);
        req.getRequestDispatcher("/views/login.jsp").forward(req, resp);
    }
}
