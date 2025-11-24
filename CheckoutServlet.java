package com.onlinefood.servlet;

import com.onlinefood.dao.OrderDao;
import com.onlinefood.dao.impl.OrderDaoImpl;
import com.onlinefood.model.CartItem;
import com.onlinefood.model.OrderItem;
import com.onlinefood.model.User;

import com.onlinefood.config.DBConfig;

import javax.servlet.ServletException;
import javax.servlet.http.*;
import java.io.IOException;
import java.sql.Connection;
import java.util.*;
import java.util.stream.Collectors;

public class CheckoutServlet extends HttpServlet {
    private OrderDao orderDao = new OrderDaoImpl();

    @Override
    protected void doPost(javax.servlet.http.HttpServletRequest req, javax.servlet.http.HttpServletResponse resp) 
            throws ServletException, IOException {
        HttpSession session = req.getSession(false);
        if (session == null) { resp.sendRedirect(req.getContextPath()+"/login.jsp"); return; }
        User u = (User) session.getAttribute("user");
        if (u == null) { resp.sendRedirect(req.getContextPath()+"/login.jsp"); return; }

        Map<Integer, CartItem> cart = (Map<Integer, CartItem>) session.getAttribute("cart");
        if (cart == null || cart.isEmpty()) { resp.sendRedirect(req.getContextPath()+"/menu"); return; }

        List<OrderItem> items = cart.values().stream()
                .map(ci -> new OrderItem(ci.getFood().getId(), ci.getFood().getName(), ci.getQuantity(), ci.getFood().getPrice()))
                .collect(Collectors.toList());

        // Transactional order creation
        try (Connection conn = DBConfig.getConnection()) {
            conn.setAutoCommit(false);
            try {
                int orderId = orderDao.createOrder(conn, u.getId(), items);
                conn.commit();

                // start background order processing thread (simulates kitchen)
                OrderProcessorThread opt = new OrderProcessorThread(orderId);
                opt.start();

                session.removeAttribute("cart");
                req.setAttribute("orderId", orderId);
                req.getRequestDispatcher("/orderSuccess.jsp").forward(req, resp);
            } catch (Exception ex) {
                conn.rollback();
                throw new ServletException("Order failed, rolled back", ex);
            }
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }
}
