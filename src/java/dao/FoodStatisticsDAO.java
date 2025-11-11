package dao;

import model.FoodStatistics;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;


public class FoodStatisticsDAO extends DAO {

    public FoodStatisticsDAO() {
        super();
    }

    public List<FoodStatistics> getFoodRevenueStats(Timestamp startDate, Timestamp endDate,
                                                     int currentPage, int recordsPerPage)
            throws SQLException {
        List<FoodStatistics> foodList = new ArrayList<>();

        int offset = (currentPage - 1) * recordsPerPage;

        StringBuilder sql = new StringBuilder();
        sql.append("SELECT ");
        sql.append("  f.id AS foodId, ");
        sql.append("  f.foodName, ");
        sql.append("  f.price AS currentPrice, ");
        sql.append("  COUNT(DISTINCT i.id) AS orderCount, ");
        sql.append("  COALESCE(SUM(id_detail.quantity), 0) AS totalQuantitySold, ");
        sql.append("  COALESCE(SUM(id_detail.quantity * id_detail.unitPrice), 0) AS totalRevenue ");
        sql.append("FROM tblFood f ");
        sql.append("LEFT JOIN tblInvoiceDetail id_detail ON f.id = id_detail.tblFoodid ");
        sql.append("LEFT JOIN tblInvoice i ON id_detail.tblInvoiceid = i.id ");

        if (startDate != null && endDate != null) {
            sql.append("WHERE i.invoiceTime BETWEEN ? AND ? ");
        }

        sql.append("GROUP BY f.id, f.foodName, f.price ");
        sql.append("ORDER BY totalRevenue DESC ");
        sql.append("LIMIT ? OFFSET ?");

        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql.toString())) {

            int paramIndex = 1;

            if (startDate != null && endDate != null) {
                ps.setTimestamp(paramIndex++, startDate);
                ps.setTimestamp(paramIndex++, endDate);
            }

            ps.setInt(paramIndex++, recordsPerPage);
            ps.setInt(paramIndex, offset);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    FoodStatistics foodStats = new FoodStatistics();

                    foodStats.setId(rs.getInt("foodId"));
                    foodStats.setFoodName(rs.getString("foodName"));
                    foodStats.setPrice(rs.getFloat("currentPrice"));

                    foodStats.setOrderCount(rs.getInt("orderCount"));
                    foodStats.setTotalQuantitySold(rs.getInt("totalQuantitySold"));
                    foodStats.setTotalRevenue(rs.getFloat("totalRevenue"));

                    foodList.add(foodStats);
                }
            }
        }

        return foodList;
    }

}
