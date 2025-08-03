<%--
  Created by IntelliJ IDEA.
  User: leviethoang
  Date: 2025/08/02
  Time: 22:22
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.*, Model.Student" %>
<html>
<head>
    <title>Danh sách sinh viên</title>
</head>
<body>
<h2>Danh sách sinh viên</h2>
<table border="1">
    <tr>
        <th>Tên</th>
        <th>Tuổi</th>
        <th>Địa chỉ</th>
        <th>Hành động</th>
    </tr>
    <%
        List<Student> students = (List<Student>) request.getAttribute("students");
        for (int i = 0; i < students.size(); i++) {
            Student s = students.get(i);
    %>
    <tr>
        <td><%= s.getName() %></td>
        <td><%= s.getAge() %></td>
        <td><%= s.getAddress() %></td>
        <td>
            <form action="edit" method="get">
                <input type="hidden" name="index" value="<%= i %>"/>
                <input type="submit" value="Sửa"/>
            </form>
            <form action="delete" method="post" style="display:inline;" onsubmit="return confirm('Bạn có chắc chắn muốn xóa sinh viên này không?');">
                <input type="hidden" name="index" value="<%= i %>"/>
                <input type="submit" value="Xóa"/>
            </form>
        </td>
    </tr>
    <% } %>
</table>
</body>
</html>

