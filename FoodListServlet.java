package com.onlinefood.servlet;

import com.onlinefood.dao.FoodDao;
import com.onlinefood.dao.impl.FoodDaoImpl;
import com.onlinefood.model.Food;

import javax.servlet.ServletException;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.List;

public class FoodListServlet extends HttpServlet {
    private FoodDao foodDao = new FoodDaoImpl();

    @Override
    protected void doGet(javax.servlet.http.HttpServletRequest req, javax.servlet.http.HttpServletResponse resp) 
            throws ServletException, IOException {
        try {
            List<Food> foods = foodDao.getAllFoods();
            req.setAttribute("foods", foods);
            req.getRequestDispatcher("/menu.jsp").forward(req, resp);
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }
}
