<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE html>
<html>
<head><title>Canciones</title></head>
<body>
    <div align="center">
        <h3>Canciones del Álbum: ${albun.titulo}</h3>
        
        <a href="/idat/detalle/registrar/${albun.albun_id}">Agregar Canción</a> | 
        <a href="/idat/albun/listado">Volver a Álbumes</a>
        <br><br>
        
        <table border="1">
            <tr>
                <th>ID</th>
                <th>Canción</th>
                <th>Duración</th>
                <th>Acción</th>
            </tr>
            <c:forEach var="d" items="${bDetalles}">
            <tr>
                <td>${d.detalle_id}</td>
                <td>${d.cancion}</td>
                <td>${d.duracion} min</td>
                <td>
                    <a href="/idat/detalle/borrar/${d.detalle_id}">Borrar</a>
                </td>
            </tr>
            </c:forEach>
        </table>
    </div>
</body>
</html>