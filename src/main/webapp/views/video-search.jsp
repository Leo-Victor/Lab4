<%@ page pageEncoding="utf-8" %>
<%@ page isELIgnored="false" %> <%@ taglib uri="jakarta.tags.core" prefix="c" %>
<%@ taglib uri="jakarta.tags.fmt" prefix="fmt" %>
 <%@ taglib uri="jakarta.tags.functions" prefix="fn" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="utf-8">
    <title>Tìm kiếm Video</title>
    <style>
        table { width: 100%; border-collapse: collapse; margin-top: 10px; }
        th, td { border: 1px solid #ddd; padding: 8px; text-align: left; }
        th { background-color: #337ab7; color: white; }
        tr:nth-child(even) { background-color: #f2f2f2; }
        .form-group { margin-bottom: 15px; }
    </style>
</head>
<body>

    <div class="form-group">
        <form action="${pageContext.request.contextPath}/video/search" method="post">
            <label>Từ khóa: </label>
            <input type="text" name="keyword" style="width: 300px;" value="${param.keyword}">
            <button type="submit">Tìm kiếm</button>
        </form>
    </div>

    <div>Kết quả:</div>
    <table>
        <thead>
            <tr>
                <th>Tiêu đề video</th>
                <th>Số lượt thích</th>
                <th>Còn hiệu lực</th>
            </tr>
        </thead>
        <tbody>
            <c:forEach var="item" items="${videos}">
                <tr>
                    <td>${item.title}</td>
                    <td>${fn:length(item.favorites)}</td>
                    <td>${item.active ? 'Đang hoạt động' : 'Ngưng hoạt động'}</td>
                </tr>
            </c:forEach>
        </tbody>
    </table>

</body>
</html>