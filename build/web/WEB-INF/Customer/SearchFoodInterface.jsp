<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>
<!DOCTYPE html>
<html>
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Tìm Kiếm Món Ăn - RestMan</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/search-food.css">
</head>
<body>
    <div class="container">
        <div class="header">
            <h1>Tìm Kiếm Thông Tin Món Ăn</h1>
        </div>

        <!-- Search Form -->
        <div class="search-section">
            <form action="${pageContext.request.contextPath}/SearchFoodServlet" method="get">
                <div class="search-box">
                    <label for="keyword">Từ khóa:</label>
                    <input type="text"
                           id="keyword"
                           name="keyword"
                           placeholder="Nhập tên món ăn..."
                           value="${searchKeyword}"
                           required>
                    <button type="submit" class="btn-search">Tìm kiếm</button>
                </div>
            </form>
        </div>

        <!-- Error Message -->
        <c:if test="${not empty errorMessage}">
            <div class="error-message">
                ${errorMessage}
            </div>
        </c:if>

        <!-- Results Section -->
        <c:if test="${not empty searchKeyword}">
            <div class="results-section">
                <h2>Kết quả tìm kiếm:</h2>

                <c:choose>
                    <c:when test="${empty foodList}">
                        <p class="no-results">Không tìm thấy món ăn nào phù hợp với từ khóa "<strong>${searchKeyword}</strong>"</p>
                    </c:when>
                    <c:otherwise>
                        <p class="result-count">Tìm thấy <strong>${foodList.size()}</strong> món ăn</p>

                        <table class="food-table">
                            <thead>
                                <tr>
                                    <th>STT</th>
                                    <th>Tên món ăn</th>
                                    <th>Giá</th>
                                    <th>Hình ảnh</th>
                                    <th>Thao tác</th>
                                </tr>
                            </thead>
                            <tbody>
                                <c:forEach var="food" items="${foodList}" varStatus="status">
                                    <tr>
                                        <td>${status.index + 1}</td>
                                        <td class="food-name">${food.foodName}</td>
                                        <td class="food-price">
                                            <fmt:formatNumber value="${food.price}" pattern="#,###"/> VNĐ
                                        </td>
                                        <td class="food-image">
                                            <c:choose>
                                                <c:when test="${not empty food.image}">
                                                    <img src="${pageContext.request.contextPath}/images/${food.image}"
                                                         alt="${food.foodName}"
                                                         onerror="this.src='${pageContext.request.contextPath}/images/no-image.jpg'">
                                                </c:when>
                                                <c:otherwise>
                                                    <span class="no-image-text">[Hình ${status.index + 1}]</span>
                                                </c:otherwise>
                                            </c:choose>
                                        </td>
                                        <td>
                                            <a href="${pageContext.request.contextPath}/FoodDetailServlet?foodId=${food.id}"
                                               class="btn-detail">Xem chi tiết</a>
                                        </td>
                                    </tr>
                                </c:forEach>
                            </tbody>
                        </table>
                    </c:otherwise>
                </c:choose>
            </div>
        </c:if>

        <!-- Back Button -->
        <div class="button-section">
            <button onclick="window.location.href='${pageContext.request.contextPath}/MainCustomerInterface.jsp'"
                    class="btn-back">Quay lại</button>
        </div>
    </div>
</body>
</html>
