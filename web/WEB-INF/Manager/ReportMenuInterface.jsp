<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Menu Báo Cáo Thống Kê - RestMan</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/report-menu.css">
</head>
<body>
    <div class="container">
        <div class="header">
            <h1>Menu Báo Cáo Thống Kê</h1>
        </div>

        <div class="menu-content">
            <a href="${pageContext.request.contextPath}/FoodRevenueServlet"
               class="btn-statistics">Xem thống kê món ăn theo doanh thu</a>
        </div>

        <div class="button-section">
            <button onclick="window.location.href='${pageContext.request.contextPath}/MainManagerInterface.jsp'"
                    class="btn-back">Quay lại</button>
        </div>
    </div>
</body>
</html>
