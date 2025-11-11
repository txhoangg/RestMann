<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>
<!DOCTYPE html>
<html>
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Chi Tiết Hóa Đơn - RestMan</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/invoice-detail.css">
</head>
<body>
    <div class="container">
        <div class="header">
            <h1>Chi Tiết Hóa Đơn</h1>
        </div>

        <c:if test="${not empty invoice}">
            <!-- Invoice Header Information -->
            <div class="invoice-header">
                <div class="info-grid">
                    <div class="info-item">
                        <span class="label">Mã hóa đơn:</span>
                        <span class="value invoice-id">${invoice.id}</span>
                    </div>
                    <div class="info-item">
                        <span class="label">Thời gian:</span>
                        <span class="value">
                            <fmt:formatDate value="${invoice.invoiceTime}"
                                            pattern="dd/MM/yyyy HH:mm"/>
                        </span>
                    </div>
                    <div class="info-item">
                        <span class="label">Bàn số:</span>
                        <span class="value">${invoice.table.tableNumber}</span>
                    </div>
                    <div class="info-item">
                        <span class="label">Nhân viên:</span>
                        <span class="value">${invoice.salesStaff.fullName}</span>
                    </div>
                </div>
            </div>

            <!-- Invoice Details Table -->
            <div class="details-section">
                <h2>Danh Sách Món Ăn</h2>
                <c:choose>
                    <c:when test="${empty invoice.invoiceDetails}">
                        <p class="no-data">Không có chi tiết món ăn.</p>
                    </c:when>
                    <c:otherwise>
                        <table class="details-table">
                            <thead>
                                <tr>
                                    <th>STT</th>
                                    <th>Tên món</th>
                                    <th>Số lượng</th>
                                    <th>Đơn giá</th>
                                    <th>Thành tiền</th>
                                </tr>
                            </thead>
                            <tbody>
                                <c:forEach var="detail" items="${invoice.invoiceDetails}" varStatus="status">
                                    <tr>
                                        <td>${status.index + 1}</td>
                                        <td class="food-name">${detail.food.foodName}</td>
                                        <td>${detail.quantity}</td>
                                        <td class="price">
                                            <fmt:formatNumber value="${detail.unitPrice}" pattern="#,###"/>
                                        </td>
                                        <td class="amount">
                                            <fmt:formatNumber value="${detail.totalAmount}" pattern="#,###"/>
                                        </td>
                                    </tr>
                                </c:forEach>
                            </tbody>
                            <tfoot>
                                <tr>
                                    <td colspan="4" class="total-label">Tổng cộng:</td>
                                    <td class="total-amount">
                                        <fmt:formatNumber value="${invoice.totalAmount}" pattern="#,###"/> đ
                                    </td>
                                </tr>
                            </tfoot>
                        </table>
                    </c:otherwise>
                </c:choose>
            </div>
        </c:if>

        <!-- Back Button -->
        <div class="button-section">
            <button onclick="history.back()" class="btn-back">Quay lại</button>
        </div>
    </div>
</body>
</html>
