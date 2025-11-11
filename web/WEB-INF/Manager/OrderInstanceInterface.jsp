<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>
<!DOCTYPE html>
<html>
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Danh Sách Các Lần Món Được Gọi - RestMan</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/order-instance.css">
</head>
<body>
    <div class="container">
        <div class="header">
            <h1>Danh Sách Các Lần Món Được Gọi</h1>
            <p class="food-name">Món: <strong>${foodName}</strong></p>
        </div>

        <!-- Time Period Display -->
        <c:if test="${not empty timePeriod}">
            <div class="time-period">
                <p>Thời gian: <strong>${timePeriod}</strong></p>
            </div>
        </c:if>

        <!-- Order Instances Table -->
        <c:choose>
            <c:when test="${empty instanceList}">
                <div class="no-data">
                    <p>Không có dữ liệu lượt gọi món trong khoảng thời gian này.</p>
                </div>
            </c:when>
            <c:otherwise>
                <div class="stats-section">
                    <table class="instance-table">
                        <thead>
                            <tr>
                                <th>STT</th>
                                <th>Mã hóa đơn</th>
                                <th>Thời gian</th>
                                <th>Bàn số</th>
                                <th>Số lượng</th>
                                <th>Đơn giá</th>
                                <th>Thành tiền</th>
                                <th>Hành động</th>
                            </tr>
                        </thead>
                        <tbody>
                            <c:forEach var="instance" items="${instanceList}" varStatus="status">
                                <tr>
                                    <td>${status.index + 1}</td>
                                    <td class="invoice-id">${instance.invoice.id}</td>
                                    <td class="order-time">
                                        <fmt:formatDate value="${instance.invoice.invoiceTime}"
                                                        pattern="dd/MM/yyyy HH:mm"/>
                                    </td>
                                    <td>${instance.invoice.table.tableNumber}</td>
                                    <td>${instance.quantity}</td>
                                    <td class="price">
                                        <fmt:formatNumber value="${instance.unitPrice}" pattern="#,###"/>
                                    </td>
                                    <td class="amount">
                                        <fmt:formatNumber value="${instance.totalAmount}" pattern="#,###"/>
                                    </td>
                                    <td>
                                        <a href="${pageContext.request.contextPath}/InvoiceDetailServlet?invoiceId=${instance.invoice.id}"
                                           class="btn-detail">Xem hóa đơn</a>
                                    </td>
                                </tr>
                            </c:forEach>
                        </tbody>
                    </table>

                    <!-- Pagination Controls -->
                    <c:if test="${totalPages > 1}">
                        <div class="pagination">
                            <c:if test="${currentPage > 1}">
                                <a href="${pageContext.request.contextPath}/OrderInstanceServlet?foodId=${foodId}&page=${currentPage - 1}<c:if test='${not empty startDate}'>&startDate=${startDate}&endDate=${endDate}</c:if>" class="page-link">« Trước</a>
                            </c:if>

                            <c:forEach begin="1" end="${totalPages}" var="i">
                                <c:choose>
                                    <c:when test="${currentPage eq i}">
                                        <span class="page-link active">${i}</span>
                                    </c:when>
                                    <c:otherwise>
                                        <a href="${pageContext.request.contextPath}/OrderInstanceServlet?foodId=${foodId}&page=${i}<c:if test='${not empty startDate}'>&startDate=${startDate}&endDate=${endDate}</c:if>" class="page-link">${i}</a>
                                    </c:otherwise>
                                </c:choose>
                            </c:forEach>

                            <c:if test="${currentPage lt totalPages}">
                                <a href="${pageContext.request.contextPath}/OrderInstanceServlet?foodId=${foodId}&page=${currentPage + 1}<c:if test='${not empty startDate}'>&startDate=${startDate}&endDate=${endDate}</c:if>" class="page-link">Sau »</a>
                            </c:if>
                        </div>
                    </c:if>
                </div>
            </c:otherwise>
        </c:choose>

        <!-- Back Button -->
        <div class="button-section">
            <button onclick="history.back()" class="btn-back">Quay lại</button>
        </div>
    </div>
</body>
</html>
