package com.example.demo.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.demo.entity.Genero;
public interface GeneroRepository extends JpaRepository<Genero, Integer> {}