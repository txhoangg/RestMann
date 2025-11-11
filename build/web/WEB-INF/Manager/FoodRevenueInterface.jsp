<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Thống Kê Món Ăn Theo Doanh Thu - RestMan</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/food-revenue.css">
</head>
<body>
    <div class="container">
        <div class="header">
            <h1>Thống Kê Món Ăn Theo Doanh Thu</h1>
        </div>

        <!-- Date Filter Form -->
        <div class="filter-section">
            <form action="${pageContext.request.contextPath}/FoodRevenueServlet" method="get">
                <div class="filter-box">
                    <div class="filter-item">
                        <label for="startDate">Từ ngày:</label>
                        <input type="date"
                               id="startDate"
                               name="startDate"
                               value="${startDate}">
                    </div>

                    <div class="filter-item">
                        <label for="endDate">Đến ngày:</label>
                        <input type="date"
                               id="endDate"
                               name="endDate"
                               value="${endDate}">
                    </div>

                    <button type="submit" class="btn-filter">Xem thống kê</button>
                </div>
            </form>
        </div>

        <!-- Error Message -->
        <c:if test="${not empty errorMessage}">
            <div class="error-message">
                ${errorMessage}
            </div>
        </c:if>

        <!-- Statistics Table -->
        <c:if test="${empty errorMessage && (not empty timePeriod || not empty foodList)}">
            <div class="stats-section">
                <c:if test="${not empty timePeriod}">
                    <p class="time-period">Thời gian: <strong>${timePeriod}</strong></p>
                </c:if>

                <c:if test="${not empty foodList}">
                    <table class="stats-table">
                            <thead>
                                <tr>
                                    <th>STT</th>
                                    <th>Tên món</th>
                                    <th>Số lần gọi</th>
                                    <th>Tổng bán</th>
                                    <th>Giá</th>
                                    <th>Doanh thu</th>
                                    <th>Hành động</th>
                                </tr>
                            </thead>
                            <tbody>
                                <c:forEach var="food" items="${foodList}" varStatus="status">
                                    <tr>
                                        <td>${status.index + 1}</td>
                                        <td class="food-name">${food.foodName}</td>
                                        <td>${food.orderCount}</td>
                                        <td>${food.totalQuantitySold}</td>
                                        <td class="price">
                                            <fmt:formatNumber value="${food.price}" pattern="#,###"/>
                                        </td>
                                        <td class="revenue">
                                            <fmt:formatNumber value="${food.totalRevenue}" pattern="#,###"/>
                                        </td>
                                        <td>
                                            <a href="${pageContext.request.contextPath}/OrderInstanceServlet?foodId=${food.id}<c:if test='${not empty startDate}'>&startDate=${startDate}&endDate=${endDate}</c:if>"
                                               class="btn-detail">Xem chi tiết</a>
                                        </td>
                                    </tr>
                                </c:forEach>
                            </tbody>
                        </table>

                    <!-- Pagination Controls -->
                    <c:if test="${totalPages > 1}">
                        <div class="pagination">
                            <c:if test="${currentPage > 1}">
                                <a href="${pageContext.request.contextPath}/FoodRevenueServlet?startDate=${startDate}&endDate=${endDate}&page=${currentPage - 1}" class="page-link">« Trước</a>
                            </c:if>

                            <c:forEach begin="1" end="${totalPages}" var="i">
                                <c:choose>
                                    <c:when test="${currentPage eq i}">
                                        <span class="page-link active">${i}</span>
                                    </c:when>
                                    <c:otherwise>
                                        <a href="${pageContext.request.contextPath}/FoodRevenueServlet?startDate=${startDate}&endDate=${endDate}&page=${i}" class="page-link">${i}</a>
                                    </c:otherwise>
                                </c:choose>
                            </c:forEach>

                            <c:if test="${currentPage lt totalPages}">
                                <a href="${pageContext.request.contextPath}/FoodRevenueServlet?startDate=${startDate}&endDate=${endDate}&page=${currentPage + 1}" class="page-link">Sau »</a>
                            </c:if>
                        </div>
                    </c:if>
                </c:if>
            </div>
        </c:if>

        <!-- Back Button -->
        <div class="button-section">
            <button onclick="history.back()" class="btn-back">Quay lại</button>
        </div>
    </div>
</body>
</html>
