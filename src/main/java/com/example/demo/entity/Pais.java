package com.example.demo.entity;
import java.io.Serializable;
import jakarta.persistence.*;

@Entity
@Table(name="paises")
public class Pais implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Integer pais_id;
    private String nombre; // Pais_Nom en tu imagen

    public Pais() {}
    public Integer getPais_id() { return pais_id; }
    public void setPais_id(Integer pais_id) { this.pais_id = pais_id; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
}