package com.example.demo.entity;
import java.io.Serializable;
import jakarta.persistence.*;

@Entity
@Table(name="generos")
public class Genero implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Integer genero_id;
    @Column(nullable=false)
    private String descripcion;
    public Genero() {}
    public Integer getGenero_id() { return genero_id; }
    public void setGenero_id(Integer genero_id) { this.genero_id = genero_id; }
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
}