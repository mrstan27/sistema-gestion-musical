<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE html>
<html>
<head><title>Listado de Álbumes</title></head>
<body>
	<div align="center">
		<h3>¡Álbumes - Listado!</h3>
		<a href="/idat/albun/registrar">Registrar Nuevo</a> | <a href="/idat/index">Volver al Menú</a>
		<br><br>
		<table border="1">
			<tr>
				<th>ID</th>
				<th>Título</th>
				<th>Fecha Lanzamiento</th>
				<th>Precio</th>
				<th>Stock</th>
				<th>Acciones</th>
			</tr>
			<c:forEach var="a" items="${bAlbunes}">
			<tr>
				<td>${a.albun_id}</td>
				<td>${a.titulo}</td>
				<td>${a.fechaLanzamiento}</td> 
				<td>S/ ${a.precio}</td>
				<td>${a.stock}</td>
				<td>
					<a href="/idat/albun/editar/${a.albun_id}">Editar</a> |
					<a href="/idat/detalle/listar/${a.albun_id}">Canciones</a>
				</td>
			</tr>
			</c:forEach>
		</table>
	</div>
</body>
</html>