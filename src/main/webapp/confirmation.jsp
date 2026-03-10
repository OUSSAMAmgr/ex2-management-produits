<%@ page import="mghira.oussama.ex2managementproduits.metier.entities.Produit" %><%--
  Created by IntelliJ IDEA.
  User: hp
  Date: 3/9/2026
  Time: 4:11 PM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%
    Produit p=(Produit)request.getAttribute("prdsaconfirmer");
//    if(request.getAttribute("prdsaconfirmer")!=null){
//        p=(Produit) request.getAttribute("prdsaconfirmer");
//    }
%>
<html>
<head>
    <title>Title</title>
</head>
<body>
<%@include file="header.jsp"%>
<div>
    <lable>id</lable>
    <label><%= p.getId()%></label>
</div>
<div>
    <lable>designation</lable>
    <label><%= p.getDesignation()%></label>
</div>
<div>
    <lable>prix</lable>
    <label><%= p.getPrix()%></label>
</div>
<div>
    <lable>quantity</lable>
    <label><%= p.getQuantity()%></label>
</div>
</body>
</html>
