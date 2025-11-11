package servlet;

import dao.FoodDAO;
import model.Food;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet(name = "SearchFoodServlet", urlPatterns = {"/SearchFoodServlet"})
public class SearchFoodServlet extends HttpServlet {

    private FoodDAO foodDAO = new FoodDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");
        response.setCharacterEncoding("UTF-8");

        String keyword = request.getParameter("keyword");

        if (keyword == null || keyword.trim().isEmpty()) {
            request.getRequestDispatcher("/WEB-INF/Customer/SearchFoodInterface.jsp")
                    .forward(request, response);
            return;
        }

        try {
            List<Food> foodList = foodDAO.getFoodList(keyword);
            request.setAttribute("foodList", foodList);
            request.setAttribute("searchKeyword", keyword);
        } catch (SQLException ex) {
            Logger.getLogger(SearchFoodServlet.class.getName()).log(Level.SEVERE, null, ex);
            request.setAttribute("errorMessage", "Lỗi kết nối cơ sở dữ liệu!");
        }

        request.getRequestDispatcher("/WEB-INF/Customer/SearchFoodInterface.jsp")
                .forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doGet(request, response);
    }

    @Override
    public String getServletInfo() {
        return "SearchFoodServlet - Tìm kiếm món ăn";
    }
}
