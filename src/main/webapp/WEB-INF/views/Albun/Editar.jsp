<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Editar Álbum</title>
</head>
<body>
    <div align="center">
        <h3>¡Álbum - Editar!</h3>
        <form:form method="post" modelAttribute="albun" action="/idat/albun/editar/${albun.albun_id}">
            
            <form:hidden path="albun_id"/>
            
            Título: <form:input path="titulo"/> <br>
            
            Fecha Lanzamiento: <form:input type="date" path="fechaLanzamiento"/> <br>
            
            Precio: <form:input type="number" step="0.01" path="precio"/> <br>
            Stock: <form:input type="number" path="stock"/> <br>
            Tipo: <form:input path="tipo"/> <br>
            
            Género: 
            <form:select path="genero.genero_id" items="${listaGeneros}" itemValue="genero_id" itemLabel="descripcion"/> <br>
            
            Cantante: 
            <form:select path="cantante.cantante_id" items="${listaCantantes}" itemValue="cantante_id" itemLabel="nombre"/> <br>
            
            País de Edición: 
            <form:select path="pais.pais_id" items="${listaPaises}" itemValue="pais_id" itemLabel="nombre"/> <br><br>
            
            <button type="submit">Actualizar</button>
            <a href="/idat/albun/listado">Cancelar</a>
        </form:form>
    </div>
</body>
</html>