package servlet;

import dao.FoodStatisticsDAO;
import model.FoodStatistics;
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

@WebServlet(name = "FoodRevenueServlet", urlPatterns = {"/FoodRevenueServlet"})
public class FoodRevenueServlet extends HttpServlet {

    private FoodStatisticsDAO foodStatisticsDAO = new FoodStatisticsDAO();
    private SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
    private SimpleDateFormat displayFormat = new SimpleDateFormat("dd/MM/yyyy");
    private static final int RECORDS_PER_PAGE = 5;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");
        response.setCharacterEncoding("UTF-8");

        String startDateStr = request.getParameter("startDate");
        String endDateStr = request.getParameter("endDate");
        String pageStr = request.getParameter("page");

        Timestamp startDate = null;
        Timestamp endDate = null;

        int currentPage = 1;
        if (pageStr != null && !pageStr.trim().isEmpty()) {
            try {
                currentPage = Integer.parseInt(pageStr);
                if (currentPage < 1) currentPage = 1;
            } catch (NumberFormatException e) {
                currentPage = 1;
            }
        }

        if (startDateStr != null && !startDateStr.trim().isEmpty() &&
            endDateStr != null && !endDateStr.trim().isEmpty()) {

            try {
                Date start = dateFormat.parse(startDateStr);
                Date end = dateFormat.parse(endDateStr);

                startDate = new Timestamp(start.getTime());
                endDate = new Timestamp(end.getTime() + (24 * 60 * 60 * 1000 - 1)); 

                request.setAttribute("startDate", startDateStr);
                request.setAttribute("endDate", endDateStr);

                int totalPages = 4;

                List<FoodStatistics> foodList = foodStatisticsDAO.getFoodRevenueStats(
                        startDate, endDate, currentPage, RECORDS_PER_PAGE);
                request.setAttribute("foodList", foodList);

                request.setAttribute("currentPage", currentPage);
                request.setAttribute("totalPages", totalPages);
                request.setAttribute("recordsPerPage", RECORDS_PER_PAGE);

                String displayStart = displayFormat.format(startDate);
                String displayEnd = displayFormat.format(endDate);
                request.setAttribute("timePeriod", displayStart + " đến " + displayEnd);

            } catch (ParseException ex) {
                Logger.getLogger(FoodRevenueServlet.class.getName()).log(Level.SEVERE, null, ex);
                request.setAttribute("errorMessage", "Định dạng ngày không hợp lệ!");
            } catch (SQLException ex) {
                Logger.getLogger(FoodRevenueServlet.class.getName()).log(Level.SEVERE, null, ex);
                request.setAttribute("errorMessage", "Lỗi kết nối cơ sở dữ liệu!");
            }
        }
        request.getRequestDispatcher("/WEB-INF/Manager/FoodRevenueInterface.jsp")
                .forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doGet(request, response);
    }

    @Override
    public String getServletInfo() {
        return "FoodRevenueServlet - Thống kê món ăn theo doanh thu";
    }
}
