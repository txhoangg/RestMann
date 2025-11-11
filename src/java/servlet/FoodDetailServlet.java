package servlet;

import dao.FoodDAO;
import model.Food;
import java.io.IOException;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet(name = "FoodDetailServlet", urlPatterns = {"/FoodDetailServlet"})
public class FoodDetailServlet extends HttpServlet {

    private FoodDAO foodDAO = new FoodDAO();


    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");
        response.setCharacterEncoding("UTF-8");

        String foodIdStr = request.getParameter("foodId");

        if (foodIdStr == null || foodIdStr.trim().isEmpty()) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Missing foodId parameter");
            return;
        }

        try {
            int foodId = Integer.parseInt(foodIdStr);

            Food food = foodDAO.getFoodDetail(foodId);

            if (food == null) {
                response.sendError(HttpServletResponse.SC_NOT_FOUND, "Không tìm thấy món ăn!");
                return;
            }

            request.setAttribute("food", food);

            request.getRequestDispatcher("/WEB-INF/Customer/FoodDetailInterface.jsp")
                    .forward(request, response);

        } catch (NumberFormatException ex) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Invalid foodId format");
        } catch (SQLException ex) {
            Logger.getLogger(FoodDetailServlet.class.getName()).log(Level.SEVERE, null, ex);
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
        return "FoodDetailServlet - Xem chi tiết món ăn";
    }
}
