<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<!DOCTYPE html>
<html>
<head><title>Agregar Canción</title></head>
<body>
    <div align="center">
        <h3>Agregar Canción a: ${albunDetalle.albun.titulo}</h3>
        
        <form:form method="post" modelAttribute="albunDetalle" action="/idat/detalle/guardar">
            <form:hidden path="detalle_id"/>
            <form:hidden path="albun.albun_id"/>
            
            Nombre de Canción: <form:input path="cancion"/> <br>
            Duración: <form:input path="duracion" type="number" step="0.01"/> <br><br>
            
            <button type="submit">Guardar</button>
            <a href="/idat/detalle/listar/${albunDetalle.albun.albun_id}">Cancelar</a>
        </form:form>
    </div>
</body>
</html>