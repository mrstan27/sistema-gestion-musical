<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<!DOCTYPE html>
<html>
<head><title>Editar País</title></head>
<body>
    <div align="center">
        <h3>Editar País</h3>
        <form:form method="post" modelAttribute="pais" action="/idat/pais/editar/${pais.pais_id}">
            <form:hidden path="pais_id"/>
            Nombre: <form:input path="nombre"/> <br><br>
            <button type="submit">Actualizar</button>
            <a href="/idat/pais/listado">Cancelar</a>
        </form:form>
    </div>
</body>
</html>