<%@ page import="java.util.*" %>
<%@ page import="com.onlinefood.model.Food" %>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<html><head><title>Menu</title></head>
<body>
<h2>Menu</h2>
<form method="post" action="cart">
<table border="1">
<tr><th>Name</th><th>Category</th><th>Price</th><th>Qty</th><th>Action</th></tr>
<%
    List<Food> foods = (List<Food>) request.getAttribute("foods");
    if (foods != null) {
        for (Food f : foods) {
%>
<tr>
<td><%=f.getName()%></td>
<td><%=f.getCategory()%></td>
<td><%=f.getPrice()%></td>
<td><input name="qty" value="1" size="2"/></td>
<td>
    <form method="post" action="cart">
        <input type="hidden" name="action" value="add"/>
        <input type="hidden" name="foodId" value="<%=f.getId()%>"/>
        Qty: <input name="qty" value="1" size="2"/>
        <button type="submit">Add</button>
    </form>
</td>
</tr>
<%
        }
    }
%>
</table>
<p><a href="cart.jsp">View Cart</a></p>
</body></html>
