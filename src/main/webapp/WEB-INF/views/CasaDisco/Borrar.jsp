<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<!DOCTYPE html>
<html>
<head><title>Borrar Casa Disquera</title></head>
<body>
    <div align="center">
        <h3>¿Desea eliminar esta casa disquera?</h3>
        <form:form method="post" modelAttribute="casaDisco" action="/idat/casadisco/borrar/${casaDisco.casa_id}">
            <form:hidden path="casa_id"/>
            <b>ID:</b> ${casaDisco.casa_id} <br>
            <b>Nombre:</b> ${casaDisco.nombre} <br><br>
            <button type="submit">Confirmar Borrado</button>
            <a href="/idat/casadisco/listado">Cancelar</a>
        </form:form>
    </div>
</body>
</html>