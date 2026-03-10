
<%--
  Created by IntelliJ IDEA.
  User: hp
  Date: 3/9/2026
  Time: 3:23 PM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Title</title>
</head>
<body>
<%@include file="header.jsp"%>
<h1>edit un produit</h1>
<br>
<form method="post" action="editProduit.do">
    <table>
        <tr>
            <td><label for="id">Id</label></td>
            <td><input type="text" name="id" id="id"></td>
        </tr>
        <tr>
            <td><label for="des">Designation</label></td>
            <td><input type="text" name="designation" id="des"></td>
        </tr>
        <tr>
            <td><label for="pr">Prix</label></td>
            <td><input type="text" name="prix" id="pr"></td>
        </tr>
        <tr>
            <td><label for="qte">Qantity</label></td>
            <td><input type="text" name="quantity" id="qte"></td>
        </tr>
    </table>
    <br>
    <button type="submit">enregistrer</button>
</form>

</body>
</html>

