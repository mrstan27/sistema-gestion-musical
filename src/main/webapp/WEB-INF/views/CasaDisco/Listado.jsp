<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE html>
<html>
<head><title>Casas Disqueras</title></head>
<body>
    <div align="center">
        <h3>Casas Disqueras</h3>
        <a href="/idat/casadisco/registrar">Nueva Casa</a> | <a href="/idat/index">Inicio</a>
        <br><br>
        <table border="1">
            <tr>
                <th>ID</th>
                <th>Nombre</th>
                <th>Acción</th>
            </tr>
            <c:forEach var="c" items="${bCasas}">
            <tr>
                <td>${c.casa_id}</td>
                <td>${c.nombre}</td>
                <td>
                    <a href="/idat/casadisco/editar/${c.casa_id}">Editar</a> |
                    <a href="/idat/casadisco/borrar/${c.casa_id}">Borrar</a>
                </td>
            </tr>
            </c:forEach>
        </table>
    </div>
</body>
</html>