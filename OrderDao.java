package com.onlinefood.dao;

import com.onlinefood.model.OrderItem;
import java.sql.Connection;
import java.util.List;

public interface OrderDao {
    // create order transactionally; returns generated order id
    int createOrder(Connection conn, int userId, List<OrderItem> items) throws Exception;
}
