package servlet;

import dao.FoodDAO;
import dao.InvoiceDAO;
import model.Food;
import model.InvoiceDetail;
import java.io.IOException;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet(name = "OrderInstanceServlet", urlPatterns = {"/OrderInstanceServlet"})
public class OrderInstanceServlet extends HttpServlet {

    private InvoiceDAO invoiceDAO = new InvoiceDAO();
    private FoodDAO foodDAO = new FoodDAO();
    private SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
    private SimpleDateFormat displayFormat = new SimpleDateFormat("dd/MM/yyyy");
    private static final int RECORDS_PER_PAGE = 5;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");
        response.setCharacterEncoding("UTF-8");

        String foodIdStr = request.getParameter("foodId");
        String startDateStr = request.getParameter("startDate");
        String endDateStr = request.getParameter("endDate");
        String pageStr = request.getParameter("page");

        if (foodIdStr == null || foodIdStr.trim().isEmpty()) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Missing foodId parameter");
            return;
        }

        try {
            int foodId = Integer.parseInt(foodIdStr);

            int currentPage = 1;
            if (pageStr != null && !pageStr.trim().isEmpty()) {
                try {
                    currentPage = Integer.parseInt(pageStr);
                    if (currentPage < 1) currentPage = 1;
                } catch (NumberFormatException e) {
                    currentPage = 1;
                }
            }

            Food food = foodDAO.getFoodDetail(foodId);
            if (food == null) {
                response.sendError(HttpServletResponse.SC_NOT_FOUND, "Không tìm thấy món ăn!");
                return;
            }
            String foodName = food.getFoodName();

            Timestamp startDate = null;
            Timestamp endDate = null;

            if (startDateStr != null && !startDateStr.trim().isEmpty() &&
                endDateStr != null && !endDateStr.trim().isEmpty()) {

                try {
                    Date start = dateFormat.parse(startDateStr);
                    Date end = dateFormat.parse(endDateStr);

                    startDate = new Timestamp(start.getTime());
                    endDate = new Timestamp(end.getTime() + (24 * 60 * 60 * 1000 - 1));

                    String displayStart = displayFormat.format(startDate);
                    String displayEnd = displayFormat.format(endDate);
                    request.setAttribute("timePeriod", displayStart + " đến " + displayEnd);
                } catch (ParseException ex) {
                    Logger.getLogger(OrderInstanceServlet.class.getName()).log(Level.SEVERE, null, ex);
                }
            }

            int totalPages = 5;

            List<InvoiceDetail> instanceList = invoiceDAO.getOrderInstancesByFood(
                    foodId, startDate, endDate, currentPage, RECORDS_PER_PAGE);

            request.setAttribute("instanceList", instanceList);
            request.setAttribute("foodName", foodName);
            request.setAttribute("foodId", foodId);
            request.setAttribute("currentPage", currentPage);
            request.setAttribute("totalPages", totalPages);
            request.setAttribute("startDate", startDateStr);
            request.setAttribute("endDate", endDateStr);

            request.getRequestDispatcher("/WEB-INF/Manager/OrderInstanceInterface.jsp")
                    .forward(request, response);

        } catch (NumberFormatException ex) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Invalid foodId format");
        } catch (SQLException ex) {
            Logger.getLogger(OrderInstanceServlet.class.getName()).log(Level.SEVERE, null, ex);
            response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR,
                    "Lỗi kết nối cơ sở dữ liệu!");
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doGet(request, response);
    }

    @Override
    public String getServletInfo() {
        return "OrderInstanceServlet - Danh sách các lần món được gọi";
    }
}
