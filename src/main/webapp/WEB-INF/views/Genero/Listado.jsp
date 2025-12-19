<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE html>
<html>
<head><title>Géneros</title></head>
<body>
    <div align="center">
        <h3>Lista de Géneros</h3>
        <a href="/idat/genero/registrar">Nuevo Género</a> | <a href="/idat/index">Inicio</a>
        <br><br>
        <table border="1">
            <tr>
                <th>ID</th>
                <th>Descripción</th>
                <th>Acción</th>
            </tr>
            <c:forEach var="g" items="${bGeneros}">
            <tr>
                <td>${g.genero_id}</td>
                <td>${g.descripcion}</td>
                <td>
                    <a href="/idat/genero/editar/${g.genero_id}">Editar</a> |
                    <a href="/idat/genero/borrar/${g.genero_id}">Borrar</a>
                </td>
            </tr>
            </c:forEach>
        </table>
    </div>
</body>
</html>