<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Sistema Musical</title>
</head>
<body>
    <div align="center">
        <h1>Sistema de Gestión Musical</h1>
        <hr>
        
        <h3>Tablas Principales</h3>
        <ul style="list-style-type: none; padding: 0;">
            <li><a href="/idat/albun/listado">Gestionar Álbumes</a></li>
            <br>
            <li><a href="/idat/cantante/listado">Gestionar Cantantes</a></li>
        </ul>
        
        <hr style="width: 50%;">
        
        <h3>Tablas padre</h3>
        <ul style="list-style-type: none; padding: 0;">
            <li><a href="/idat/genero/listado">1. Géneros</a></li>
            <li><a href="/idat/pais/listado">2. Países</a></li>
            <li><a href="/idat/casadisco/listado">3. Casas Disqueras</a></li>
        </ul>
    </div>
</body>
</html>