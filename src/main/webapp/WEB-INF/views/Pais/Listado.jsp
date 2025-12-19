<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE html>
<html>
<head><title>Países</title></head>
<body>
    <div align="center">
        <h3>Lista de Países</h3>
        <a href="/idat/pais/registrar">Nuevo País</a> | <a href="/idat/index">Inicio</a>
        <br><br>
        <table border="1">
            <tr>
                <th>ID</th>
                <th>Nombre</th>
                <th>Acción</th>
            </tr>
            <c:forEach var="p" items="${bPaises}">
            <tr>
                <td>${p.pais_id}</td>
                <td>${p.nombre}</td>
                <td>
                    <a href="/idat/pais/editar/${p.pais_id}">Editar</a> |
                    <a href="/idat/pais/borrar/${p.pais_id}">Borrar</a>
                </td>
            </tr>
            </c:forEach>
        </table>
    </div>
</body>
</html>