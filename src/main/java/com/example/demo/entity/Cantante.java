package com.example.demo.entity;
import java.io.Serializable;
import jakarta.persistence.*;

@Entity
@Table(name="cantantes")
public class Cantante implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Integer cantante_id;
    private String nombre; // CantanteName

    @ManyToOne
    @JoinColumn(name="pais_id", nullable=false)
    private Pais pais;

    @ManyToOne
    @JoinColumn(name="casa_id", nullable=false)
    private CasaDisco casaDisco;

    public Cantante() {}
    public Integer getCantante_id() { return cantante_id; }
    public void setCantante_id(Integer cantante_id) { this.cantante_id = cantante_id; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public Pais getPais() { return pais; }
    public void setPais(Pais pais) { this.pais = pais; }
    public CasaDisco getCasaDisco() { return casaDisco; }
    public void setCasaDisco(CasaDisco casaDisco) { this.casaDisco = casaDisco; }
}