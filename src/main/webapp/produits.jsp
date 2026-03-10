<%--
  Created by IntelliJ IDEA.
  User: hp
  Date: 3/9/2026
  Time: 11:43 AM
  To change this template use File | Settings | File Templates.
--%>
<%@ page import="mghira.oussama.ex2managementproduits.web.ProduitModel" %>
<%@ page import="java.util.ArrayList" %>
<%@ page import="mghira.oussama.ex2managementproduits.metier.entities.Produit" %>
<%@ page import="java.sql.SQLOutput" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%
    ProduitModel produitModel;
    if(request.getAttribute("produitmodel")!=null){
        produitModel=(ProduitModel) request.getAttribute("produitmodel");
    }else {
        produitModel=new ProduitModel();
    }
%>
<html>
<head>
    <title>produits</title>
</head>
<body>
<%@ include file="header.jsp" %>
    <h1>recherche des produits</h1>
    <form action="chercher.do" method="get">
        <table>
            <tr >
                <td> <label for="motcle"> Mot Cle</label> </td>
                <td> <input type="text" name="motcle" id="motcle" value="<%= produitModel.getMotCle() %>"></td>
                <td> <button type="submit">Chercher</button></td>
            </tr>

        </table>
    </form>

    <table>
            <tr>
                <th>ID</th>
                <th>DESIGNATION</th>
                <th>PRIX</th>
                <th>QUANTITY</th>
            </tr>
            <%  if(produitModel.getProduits()!=null){
                for(Produit p : produitModel.getProduits()){
            %>
            <tr>
                <td> <%= p.getId() %> </td>
                <td> <%= p.getDesignation() %> </td>
                <td> <%= p.getPrix() %> </td>
                <td> <%= p.getQuantity() %> </td>
                <td> <a onclick="return confirm('Etes vous sur de supprimer le produits')" href="supprimer.do?id=<%= p.getId() %>">Supprimer</a></td>
                <td> <a onclick="return confirm('Etes vous sur de modifier le produits')" href="edit.do?id=<%= p.getId() %>">Edit</a></td>
            </tr>
            <%
                    }
                }
            %>
        </table>
</body>
</html>
