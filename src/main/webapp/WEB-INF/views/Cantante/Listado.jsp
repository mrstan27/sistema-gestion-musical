<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE html>
<html>
<head><title>Lista de Cantantes</title></head>
<body>
    <div align="center">
        <h3>Lista de Cantantes</h3>
        <a href="/idat/cantante/registrar">Registrar Nuevo</a> | <a href="/idat/index">Inicio</a>
        <br><br>
        <table border="1">
            <tr>
                <th>ID</th><th>Nombre</th><th>País</th><th>Casa Discográfica</th>
            </tr>
            <c:forEach var="c" items="${bCantantes}">
            <tr>
                <td>${c.cantante_id}</td>
                <td>${c.nombre}</td>
                <td>${c.pais.nombre}</td>
                <td>${c.casaDisco.nombre}</td>
            </tr>
            </c:forEach>
        </table>
    </div>
</body>
</html>