<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>RestMan - Khách Hàng</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/customer-main.css">
</head>
<body>
    <div class="container">
        <div class="header">
            <h1>RestMan</h1>
            <p class="subtitle">Hệ Thống Quản Lý Nhà Hàng</p>
        </div>

        <div class="content">
            <h2>Trang Chủ Khách Hàng</h2>

            <div class="menu-section">
                <a href="${pageContext.request.contextPath}/SearchFoodServlet" class="menu-button">                
                    <span class="text">Tìm kiếm món ăn</span>
                </a>
            </div>
        </div>
    </div>
</body>
</html>
