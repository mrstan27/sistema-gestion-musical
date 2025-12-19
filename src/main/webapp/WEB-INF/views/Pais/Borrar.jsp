<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<!DOCTYPE html>
<html>
<head><title>Borrar País</title></head>
<body>
    <div align="center">
        <h3>¿Desea eliminar este país?</h3>
        <form:form method="post" modelAttribute="pais" action="/idat/pais/borrar/${pais.pais_id}">
            <form:hidden path="pais_id"/>
            <b>ID:</b> ${pais.pais_id} <br>
            <b>Nombre:</b> ${pais.nombre} <br><br>
            <button type="submit">Confirmar Borrado</button>
            <a href="/idat/pais/listado">Cancelar</a>
        </form:form>
    </div>
</body>
</html>