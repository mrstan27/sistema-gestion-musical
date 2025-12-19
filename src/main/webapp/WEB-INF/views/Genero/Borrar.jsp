<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<!DOCTYPE html>
<html>
<head><title>Borrar Género</title></head>
<body>
    <div align="center">
        <h3>¿Desea eliminar este género?</h3>
        <form:form method="post" modelAttribute="genero" action="/idat/genero/borrar/${genero.genero_id}">
            <form:hidden path="genero_id"/>
            <b>ID:</b> ${genero.genero_id} <br>
            <b>Descripción:</b> ${genero.descripcion} <br><br>
            <button type="submit">Confirmar Borrado</button>
            <a href="/idat/genero/listado">Cancelar</a>
        </form:form>
    </div>
</body>
</html>