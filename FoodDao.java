package com.onlinefood.dao;

import com.onlinefood.model.Food;
import java.util.List;

public interface FoodDao {
    List<Food> getAllFoods() throws Exception;
    Food getFoodById(int id) throws Exception;
}
