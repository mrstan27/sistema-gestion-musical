<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<!DOCTYPE html>
<html>
<head><title>Editar Género</title></head>
<body>
    <div align="center">
        <h3>Editar Género</h3>
        <form:form method="post" modelAttribute="genero" action="/idat/genero/editar/${genero.genero_id}">
            <form:hidden path="genero_id"/>
            Descripción: <form:input path="descripcion"/> <br><br>
            <button type="submit">Actualizar</button>
            <a href="/idat/genero/listado">Cancelar</a>
        </form:form>
    </div>
</body>
</html>