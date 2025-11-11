package dao;

import model.Invoice;
import model.InvoiceDetail;
import model.Table;
import model.SalesStaff;
import model.Food;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;


public class InvoiceDAO extends DAO {

    public InvoiceDAO() {
        super();
    }

    public Invoice getInvoiceDetail(String invoiceId) throws SQLException {
        Invoice invoice = null;

        StringBuilder sql = new StringBuilder();
        sql.append("SELECT ");
        sql.append("  i.id, ");
        sql.append("  i.invoiceTime, ");
        sql.append("  i.totalAmount, ");
        sql.append("  t.id AS tableId, ");
        sql.append("  t.tableNumber, ");
        sql.append("  ss.id AS salesStaffId, ");
        sql.append("  s.id AS staffId, ");
        sql.append("  s.position, ");
        sql.append("  m.id AS memberId, ");
        sql.append("  m.username, ");
        sql.append("  m.password, ");
        sql.append("  m.fullName, ");
        sql.append("  m.email, ");
        sql.append("  m.phone, ");
        sql.append("  m.address, ");
        sql.append("  m.role, ");
        sql.append("  m.birthDate ");
        sql.append("FROM tblInvoice i ");
        sql.append("INNER JOIN tblTable t ON i.tblTableid = t.id ");
        sql.append("INNER JOIN tblSalesStaff ss ON i.tblSalesStaffid = ss.id ");
        sql.append("INNER JOIN tblStaff s ON ss.tblStaffid = s.id ");
        sql.append("INNER JOIN tblMember m ON s.tblMemberid = m.id ");
        sql.append("WHERE i.id = ?");

        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql.toString())) {

            ps.setString(1, invoiceId);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    invoice = new Invoice();

                    invoice.setId(rs.getString("id"));
                    invoice.setInvoiceTime(rs.getTimestamp("invoiceTime"));
                    invoice.setTotalAmount(rs.getFloat("totalAmount"));

                    Table table = new Table();
                    table.setId(rs.getInt("tableId"));
                    table.setTableNumber(rs.getInt("tableNumber"));

                    SalesStaff salesStaff = new SalesStaff();
                    salesStaff.setSalesStaffId(rs.getInt("salesStaffId"));
                    salesStaff.setStaffId(rs.getInt("staffId"));
                    salesStaff.setPosition(rs.getString("position"));

                    salesStaff.setId(rs.getInt("memberId"));
                    salesStaff.setUsername(rs.getString("username"));
                    salesStaff.setPassword(rs.getString("password"));
                    salesStaff.setFullName(rs.getString("fullName"));
                    salesStaff.setEmail(rs.getString("email"));
                    salesStaff.setPhone(rs.getString("phone"));
                    salesStaff.setAddress(rs.getString("address"));
                    salesStaff.setRole(rs.getString("role"));
                    salesStaff.setBirthDate(rs.getDate("birthDate"));

                    invoice.setTable(table);
                    invoice.setSalesStaff(salesStaff);

                    invoice.setInvoiceDetails(getInvoiceDetailsByInvoiceId(invoiceId));
                }
            }
        }

        return invoice;
    }

    private List<InvoiceDetail> getInvoiceDetailsByInvoiceId(String invoiceId)
            throws SQLException {
        List<InvoiceDetail> details = new ArrayList<>();

        StringBuilder sql = new StringBuilder();
        sql.append("SELECT ");
        sql.append("  id_detail.id, ");
        sql.append("  id_detail.quantity, ");
        sql.append("  id_detail.unitPrice, ");
        sql.append("  f.id AS foodId, ");
        sql.append("  f.foodName, ");
        sql.append("  f.price, ");
        sql.append("  f.description, ");
        sql.append("  f.image ");
        sql.append("FROM tblInvoiceDetail id_detail ");
        sql.append("INNER JOIN tblFood f ON id_detail.tblFoodid = f.id ");
        sql.append("WHERE id_detail.tblInvoiceid = ?");

        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql.toString())) {

            ps.setString(1, invoiceId);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    InvoiceDetail detail = new InvoiceDetail();

                    detail.setId(rs.getInt("id"));
                    detail.setQuantity(rs.getInt("quantity"));
                    detail.setUnitPrice(rs.getFloat("unitPrice"));

                    Food food = new Food();
                    food.setId(rs.getInt("foodId"));
                    food.setFoodName(rs.getString("foodName"));
                    food.setPrice(rs.getFloat("price"));
                    food.setDescription(rs.getString("description"));
                    food.setImage(rs.getString("image"));

                    detail.setFood(food);
                    details.add(detail);
                }
            }
        }

        return details;
    }

    public List<InvoiceDetail> getOrderInstancesByFood(int foodId, Timestamp startDate,
                                                        Timestamp endDate, int currentPage,
                                                        int recordsPerPage)
            throws SQLException {
        List<InvoiceDetail> detailList = new ArrayList<>();

        int offset = (currentPage - 1) * recordsPerPage;

        StringBuilder sql = new StringBuilder();
        sql.append("SELECT ");
        sql.append("  id_detail.id, ");
        sql.append("  id_detail.quantity, ");
        sql.append("  id_detail.unitPrice, ");
        sql.append("  i.id AS invoiceId, ");
        sql.append("  i.invoiceTime, ");
        sql.append("  i.totalAmount, ");
        sql.append("  t.id AS tableId, ");
        sql.append("  t.tableNumber, ");
        sql.append("  f.id AS foodId, ");
        sql.append("  f.foodName, ");
        sql.append("  f.price, ");
        sql.append("  f.description, ");
        sql.append("  f.image ");
        sql.append("FROM tblInvoiceDetail id_detail ");
        sql.append("INNER JOIN tblInvoice i ON id_detail.tblInvoiceid = i.id ");
        sql.append("INNER JOIN tblTable t ON i.tblTableid = t.id ");
        sql.append("INNER JOIN tblFood f ON id_detail.tblFoodid = f.id ");
        sql.append("WHERE id_detail.tblFoodid = ? ");

        if (startDate != null && endDate != null) {
            sql.append("AND i.invoiceTime BETWEEN ? AND ? ");
        }

        sql.append("ORDER BY i.invoiceTime DESC ");
        sql.append("LIMIT ? OFFSET ?");

        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql.toString())) {

            int paramIndex = 1;
            ps.setInt(paramIndex++, foodId);

            if (startDate != null && endDate != null) {
                ps.setTimestamp(paramIndex++, startDate);
                ps.setTimestamp(paramIndex++, endDate);
            }

            ps.setInt(paramIndex++, recordsPerPage);
            ps.setInt(paramIndex, offset);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    InvoiceDetail detail = new InvoiceDetail();
                    detail.setId(rs.getInt("id"));
                    detail.setQuantity(rs.getInt("quantity"));
                    detail.setUnitPrice(rs.getFloat("unitPrice"));

                    Table table = new Table();
                    table.setId(rs.getInt("tableId"));
                    table.setTableNumber(rs.getInt("tableNumber"));

                    Invoice invoice = new Invoice();
                    invoice.setId(rs.getString("invoiceId"));
                    invoice.setInvoiceTime(rs.getTimestamp("invoiceTime"));
                    invoice.setTotalAmount(rs.getFloat("totalAmount"));
                    invoice.setTable(table);

                    Food food = new Food();
                    food.setId(rs.getInt("foodId"));
                    food.setFoodName(rs.getString("foodName"));
                    food.setPrice(rs.getFloat("price"));
                    food.setDescription(rs.getString("description"));
                    food.setImage(rs.getString("image"));

                    detail.setInvoice(invoice);
                    detail.setFood(food);

                    detailList.add(detail);
                }
            }
        }

        return detailList;
    }
}
