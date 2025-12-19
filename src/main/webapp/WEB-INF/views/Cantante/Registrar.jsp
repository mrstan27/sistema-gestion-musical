<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<!DOCTYPE html>
<html>
<head><title>Registrar Cantante</title></head>
<body>
    <div align="center">
        <h3>Registrar Cantante</h3>
        <form:form method="post" modelAttribute="cantante" action="/idat/cantante/registrar">
            Nombre: <form:input path="nombre"/> <br>
            
            País de Origen: 
            <form:select path="pais.pais_id" items="${bPaises}" itemValue="pais_id" itemLabel="nombre"/> <br>
            
            Casa Discográfica: 
            <form:select path="casaDisco.casa_id" items="${bCasas}" itemValue="casa_id" itemLabel="nombre"/> <br><br>
            
            <button type="submit">Guardar</button>
            <button type="button" onclick="location.href='/idat/cantante/listado'">Cancelar</button>
        </form:form>
    </div>
</body>
</html>