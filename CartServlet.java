package com.onlinefood.servlet;

import com.onlinefood.dao.impl.FoodDaoImpl;
import com.onlinefood.model.CartItem;
import com.onlinefood.model.Food;

import javax.servlet.ServletException;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.*;

public class CartServlet extends HttpServlet {
    // cart stored in session as Map<Integer, CartItem>
    @Override
    protected void doPost(javax.servlet.http.HttpServletRequest req, javax.servlet.http.HttpServletResponse resp) 
            throws ServletException, IOException {
        String action = req.getParameter("action");
        HttpSession session = req.getSession(true);
        Map<Integer, CartItem> cart = (Map<Integer, CartItem>) session.getAttribute("cart");
        if (cart == null) cart = new HashMap<>();
        FoodDaoImpl dao = new FoodDaoImpl();
        try {
            if ("add".equals(action)) {
                int id = Integer.parseInt(req.getParameter("foodId"));
                int qty = Integer.parseInt(req.getParameter("qty"));
                Food f = dao.getFoodById(id);
                if (f != null) {
                    CartItem it = cart.get(id);
                    if (it == null) cart.put(id, new CartItem(f, qty));
                    else it.setQuantity(it.getQuantity() + qty);
                }
            } else if ("remove".equals(action)) {
                int id = Integer.parseInt(req.getParameter("foodId"));
                cart.remove(id);
            } else if ("clear".equals(action)) {
                cart.clear();
            }
            session.setAttribute("cart", cart);
            resp.sendRedirect(req.getContextPath() + "/cart.jsp");
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }
}
