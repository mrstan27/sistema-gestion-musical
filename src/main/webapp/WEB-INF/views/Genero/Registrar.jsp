<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<!DOCTYPE html>
<html>
<head><title>Registrar Género</title></head>
<body>
    <div align="center">
        <h3>Registrar Género</h3>
        <form:form method="post" modelAttribute="genero" action="/idat/genero/registrar">
            Descripción: <form:input path="descripcion"/> <br><br>
            <button type="submit">Guardar</button>
            <a href="/idat/genero/listado">Cancelar</a>
        </form:form>
    </div>
</body>
</html>