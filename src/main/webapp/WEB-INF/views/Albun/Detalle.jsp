<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head><title>Detalle Álbum</title></head>
<body>
    <div align="center">
        <h3>¡Detalle del Álbum!</h3>
        <b>ID:</b> ${albun.albun_id} <br>
        <b>Título:</b> ${albun.titulo} <br>
        <b>Fecha:</b> ${albun.fechaLanzamiento} <br> 
        <b>Precio:</b> ${albun.precio} <br>
        <b>Stock:</b> ${albun.stock} <br>
        <b>Género:</b> ${albun.genero.descripcion} <br>
        <b>Cantante:</b> ${albun.cantante.nombre} <br><br>
        
        <a href="/idat/albun/listado">Volver</a>
    </div>
</body>
</html>