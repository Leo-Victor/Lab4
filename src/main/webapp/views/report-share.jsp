<%@ page pageEncoding="utf-8"%>
<%@ page isELIgnored="false" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<%@ taglib uri="jakarta.tags.fmt" prefix="fmt" %>
<html>
<head>
    <meta charset="utf-8">
    <title>Thống kê chia sẻ</title>
    <style>
        table { width: 100%; border-collapse: collapse; margin-top: 20px; }
        th, td { border: 1px solid #ddd; padding: 8px; text-align: left; }
        th { background-color: #337ab7; color: white; }
        tr:nth-child(even) { background-color: #f2f2f2; }
    </style>
</head>
<body>

    <h3>THỐNG KÊ LƯỢT CHIA SẺ</h3>

    <table>
        <thead>
            <tr>
                <th>Tiêu đề video</th>
                <th>Số lượt chia sẻ</th>
                <th>Ngày chia sẻ đầu tiên</th>
                <th>Ngày chia sẻ cuối cùng</th>
            </tr>
        </thead>
        <tbody>
            <c:forEach var="rpt" items="${reports}">
                <tr>
                    <td>${rpt.group}</td>
                    <td>${rpt.likes}</td>

                    <td>
                        <fmt:formatDate value="${rpt.oldest}" pattern="dd-MM-yyyy"/>
                    </td>
                    <td>
                        <fmt:formatDate value="${rpt.newest}" pattern="dd-MM-yyyy"/>
                    </td>
                </tr>
            </c:forEach>
        </tbody>
    </table>

</body>
</html>