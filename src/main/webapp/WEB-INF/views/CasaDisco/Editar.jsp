<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<!DOCTYPE html>
<html>
<head><title>Editar Casa Disquera</title></head>
<body>
    <div align="center">
        <h3>Editar Casa Disquera</h3>
        <form:form method="post" modelAttribute="casaDisco" action="/idat/casadisco/editar/${casaDisco.casa_id}">
            <form:hidden path="casa_id"/>
            Nombre: <form:input path="nombre"/> <br><br>
            <button type="submit">Actualizar</button>
            <a href="/idat/casadisco/listado">Cancelar</a>
        </form:form>
    </div>
</body>
</html>