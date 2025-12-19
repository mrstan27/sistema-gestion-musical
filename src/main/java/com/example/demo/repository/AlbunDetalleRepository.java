package com.example.demo.repository;

import java.util.Collection;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import com.example.demo.entity.AlbunDetalle;

@Repository
public interface AlbunDetalleRepository extends JpaRepository<AlbunDetalle, Integer> {
    
    // SQL Nativo para filtrar por la FK del álbum
    @Query(value = "SELECT * FROM albun_detalles WHERE albun_id = :idAlbun", nativeQuery = true)
    Collection<AlbunDetalle> listarPorAlbun(@Param("idAlbun") Integer idAlbun);
}