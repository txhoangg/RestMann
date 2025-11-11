package dao;

import model.Food;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class FoodDAO extends DAO {

    public FoodDAO() {
        super();
    }

    public List<Food> getFoodList(String keyword) throws SQLException {
        List<Food> foodList = new ArrayList<>();

        String sql = "SELECT id, foodName, price, description, image " +
                     "FROM tblFood " +
                     "WHERE LOWER(foodName) LIKE ?";

        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            String searchKeyword = "%" + keyword.toLowerCase() + "%";
            ps.setString(1, searchKeyword);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Food food = new Food();
                    food.setId(rs.getInt("id"));
                    food.setFoodName(rs.getString("foodName"));
                    food.setPrice(rs.getFloat("price"));
                    food.setDescription(rs.getString("description"));
                    food.setImage(rs.getString("image"));

                    foodList.add(food);
                }
            } 
        } 
        return foodList;
    }

    public Food getFoodDetail(int foodId) throws SQLException {
        Food food = null;

        String sql = "SELECT id, foodName, price, description, image " +
                     "FROM tblFood " +
                     "WHERE id = ?";

        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, foodId);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    food = new Food();
                    food.setId(rs.getInt("id"));
                    food.setFoodName(rs.getString("foodName"));
                    food.setPrice(rs.getFloat("price"));
                    food.setDescription(rs.getString("description"));
                    food.setImage(rs.getString("image"));
                }
            }
        }

        return food;
    }
}
