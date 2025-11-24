package com.onlinefood.dao.impl;

import com.onlinefood.dao.OrderDao;
import com.onlinefood.model.OrderItem;

import java.sql.*;
import java.util.List;

public class OrderDaoImpl implements OrderDao {

    @Override
    public int createOrder(Connection conn, int userId, List<OrderItem> items) throws Exception {
        String insertOrder = "INSERT INTO orders(user_id, total_amount) VALUES(?, ?)";
        String insertItem = "INSERT INTO order_items(order_id, food_id, food_name, qty, price) VALUES(?, ?, ?, ?, ?)";
        double total = items.stream().mapToDouble(i -> i.getPrice() * i.getQuantity()).sum();

        try (PreparedStatement psOrder = conn.prepareStatement(insertOrder, Statement.RETURN_GENERATED_KEYS)) {
            psOrder.setInt(1, userId);
            psOrder.setDouble(2, total);
            psOrder.executeUpdate();
            try (ResultSet keys = psOrder.getGeneratedKeys()) {
                if (!keys.next()) throw new SQLException("Unable to generate order id");
                int orderId = keys.getInt(1);

                try (PreparedStatement psItem = conn.prepareStatement(insertItem)) {
                    for (OrderItem it : items) {
                        psItem.setInt(1, orderId);
                        psItem.setInt(2, it.getFoodId());
                        psItem.setString(3, it.getFoodName());
                        psItem.setInt(4, it.getQuantity());
                        psItem.setDouble(5, it.getPrice());
                        psItem.addBatch();
                    }
                    psItem.executeBatch();
                }
                return orderId;
            }
        }
    }
}
