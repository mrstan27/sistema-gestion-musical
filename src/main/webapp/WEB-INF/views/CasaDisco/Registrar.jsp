<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<!DOCTYPE html>
<html>
<head><title>Registrar Casa Disquera</title></head>
<body>
    <div align="center">
        <h3>Registrar Casa Disquera</h3>
        <form:form method="post" modelAttribute="casaDisco" action="/idat/casadisco/registrar">
            Nombre: <form:input path="nombre"/> <br><br>
            <button type="submit">Guardar</button>
            <a href="/idat/casadisco/listado">Cancelar</a>
        </form:form>
    </div>
</body>
</html>