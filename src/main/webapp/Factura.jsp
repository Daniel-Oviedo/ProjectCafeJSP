<%-- 
    Document   : Factura
    Created on : Oct 23, 2025, 11:33:57 AM
    Author     : danie
--%>

<%@page import="com.mycompany.cafesircofweb.logica.Cafe"%>
<%@page import="java.util.List"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
    </head>
    <body>
         <h1>Lista de Pedidos de Café</h1>

    <%
        List<Cafe> listaPedidos = (List<Cafe>) session.getAttribute("ListaPedidos");
        if(listaPedidos != null && !listaPedidos.isEmpty()){
            int cont = 1;
            for(Cafe cafe : listaPedidos){
    %>
                <p><b>Pedido N° <%= cont %></b></p>
                <p>Nombre Cliente: <%= cafe.getNombreclie() %></p>
                <p>Tipo de Café: <%= cafe.getTipo() %></p>
                <p>Término: <%= cafe.getTermino() %></p>
                <p>Cantidad: <%= cafe.getCantidad() %></p>
                <p>Ubicación: <%= cafe.getUbicacionEnvi() %></p>
                <p>Fecha Pedido: <%= cafe.getFechaPedi() %></p>
                <hr>
    <%
                cont++;
            }
        } else {
    %>
        <p>No hay pedidos aún.</p>
    <%
        }
    %>
    </body>
</html>
