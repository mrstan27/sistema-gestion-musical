package com.example.demo.entity;
import java.io.Serializable;
import jakarta.persistence.*;

@Entity
@Table(name="casas_disco")
public class CasaDisco implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Integer casa_id;
    private String nombre;

    public CasaDisco() {}
    public Integer getCasa_id() { return casa_id; }
    public void setCasa_id(Integer casa_id) { this.casa_id = casa_id; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
}