package com.example.demo.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.demo.entity.*;

public interface CantanteRepository extends JpaRepository<Cantante, Integer> {}
// Asegúrate de tener AlbunRepository, GeneroRepository y CasaDiscoRepository también.