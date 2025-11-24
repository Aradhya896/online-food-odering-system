package com.onlinefood.servlet;

import com.onlinefood.dao.UserDao;
import com.onlinefood.dao.impl.UserDaoImpl;
import com.onlinefood.model.User;

import javax.servlet.ServletException;
import javax.servlet.http.*;
import java.io.IOException;

public class LoginServlet extends HttpServlet {
    private UserDao userDao = new UserDaoImpl();

    @Override
    protected void doPost(javax.servlet.http.HttpServletRequest req, javax.servlet.http.HttpServletResponse resp) 
            throws ServletException, IOException {
        String username = req.getParameter("username");
        String password = req.getParameter("password");
        try {
            User u = userDao.findByUsernameAndPassword(username, password);
            if (u != null) {
                HttpSession session = req.getSession(true);
                session.setAttribute("user", u);
                resp.sendRedirect(req.getContextPath() + "/menu");
            } else {
                req.setAttribute("error", "Invalid credentials");
                req.getRequestDispatcher("/login.jsp").forward(req, resp);
            }
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }
}
