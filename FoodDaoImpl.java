package com.onlinefood.dao.impl;

import com.onlinefood.dao.FoodDao;
import com.onlinefood.model.Food;
import com.onlinefood.config.DBConfig;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class FoodDaoImpl implements FoodDao {

    @Override
    public List<Food> getAllFoods() throws Exception {
        List<Food> list = new ArrayList<>();
        String sql = "SELECT id,name,category,price FROM food";
        try (Connection c = DBConfig.getConnection();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(new Food(rs.getInt(1), rs.getString(2), rs.getString(3), rs.getDouble(4)));
            }
        }
        return list;
    }

    @Override
    public Food getFoodById(int id) throws Exception {
        String sql = "SELECT id,name,category,price FROM food WHERE id = ?";
        try (Connection c = DBConfig.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Food(rs.getInt(1), rs.getString(2), rs.getString(3), rs.getDouble(4));
                }
            }
        }
        return null;
    }
}
