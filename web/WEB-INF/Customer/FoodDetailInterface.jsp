<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>
<!DOCTYPE html>
<html>
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Chi Tiết Món Ăn - RestMan</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/food-detail.css">
</head>
<body>
    <div class="container">
        <div class="header">
            <h1>Chi Tiết Thông Tin Món Ăn</h1>
        </div>

        <div class="detail-content">
            <!-- Food Image -->
            <div class="food-image-section">
                <c:choose>
                    <c:when test="${not empty food.image}">
                        <img src="${pageContext.request.contextPath}/images/${food.image}"
                             alt="${food.foodName}"
                             class="food-image-large"
                             onerror="this.src='${pageContext.request.contextPath}/images/no-image.jpg'">
                    </c:when>
                    <c:otherwise>
                        <div class="no-image-placeholder">
                            <p>[Hình ảnh<br>Món ăn]</p>
                        </div>
                    </c:otherwise>
                </c:choose>
            </div>

            <!-- Food Information - CHỈ 5 THUỘC TÍNH -->
            <div class="food-info-section">
                <table class="info-table">
                    <tr>
                        <th>Tên món</th>
                        <td>${food.foodName}</td>
                    </tr>
                    <tr>
                        <th>Giá</th>
                        <td class="price">
                            <fmt:formatNumber value="${food.price}" pattern="#,###"/> VNĐ
                        </td>
                    </tr>
                    <tr>
                        <th>Mô tả</th>
                        <td>
                            <c:choose>
                                <c:when test="${not empty food.description}">
                                    ${food.description}
                                </c:when>
                                <c:otherwise>
                                    <span class="no-info">Chưa có thông tin</span>
                                </c:otherwise>
                            </c:choose>
                        </td>
                    </tr>
                </table>
            </div>
        </div>

        <!-- Back Button -->
        <div class="button-section">
            <button onclick="history.back()" class="btn-back">Quay lại</button>
        </div>
    </div>
</body>
</html>
