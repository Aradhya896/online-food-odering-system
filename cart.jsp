<%@ page import="java.util.*" %>
<%@ page import="com.onlinefood.model.CartItem" %>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<html><head><title>Cart</title></head>
<body>
<h2>Your Cart</h2>
<%
    Map<Integer, CartItem> cart = (Map<Integer, CartItem>) session.getAttribute("cart");
    if (cart == null || cart.isEmpty()) {
%>
<p>Cart is empty. <a href="menu">Go to menu</a></p>
<%
    } else {
%>
<form method="post" action="checkout">
<table border="1">
<tr><th>Item</th><th>Qty</th><th>Price</th></tr>
<%
    double total = 0;
    for (CartItem it : cart.values()) {
        total += it.getTotalPrice();
%>
<tr>
<td><%=it.getFood().getName()%></td>
<td><%=it.getQuantity()%></td>
<td><%=it.getTotalPrice()%></td>
</tr>
<%
    }
%>
</table>
<p>Total: <%= total %></p>
<button type="submit">Checkout</button>
</form>
<%
    }
%>
</body></html>
