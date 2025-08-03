<%--
  Created by IntelliJ IDEA.
  User: leviethoang
  Date: 2025/08/03
  Time: 19:24
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="Model.Student" %>
<%@ page import="java.util.List" %>
<html>
<head><title>Danh sách sinh viên</title></head>
<body>
<h2>Danh sách sinh viên</h2>

<table border="1">
  <tr>
    <th>Tên</th>
    <th>Tuổi</th>
    <th>Địa chỉ</th>
  </tr>
  <%
    List<Student> students = (List<Student>) request.getAttribute("students");
    for (Student s : students) {
  %>
  <tr>
    <td><%= s.getName() %></td>
    <td><%= s.getAge() %></td>
    <td><%= s.getAddress() %></td>
  </tr>
  <% } %>
</table>

<form action="logout" method="get">
  <input type="submit" value="Đăng xuất" />
</form>
</body>
</html>

