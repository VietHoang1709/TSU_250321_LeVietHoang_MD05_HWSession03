<%--
  Created by IntelliJ IDEA.
  User: leviethoang
  Date: 2025/08/02
  Time: 21:52
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="Model.Product" %>
<%@ page import="java.util.List" %>

<html>
<head>
  <title>Danh sách sản phẩm</title>
</head>
<body>
<h2>Danh sách sản phẩm</h2>

<table border="1" cellpadding="5">
  <tr>
    <th>ID</th>
    <th>Tên</th>
    <th>Giá</th>
    <th>Mô tả</th>
  </tr>

  <%
    List<Product> productList = (List<Product>) request.getAttribute("productList");
    for (Product p : productList) {
  %>
  <tr>
    <td><%= p.getId() %></td>
    <td><%= p.getName() %></td>
    <td><%= p.getPrice() %></td>
    <td><%= p.getDescription() %></td>
  </tr>
  <% } %>
</table>

</body>
</html>

