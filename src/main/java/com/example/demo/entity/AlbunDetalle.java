package com.example.demo.entity;

import java.io.Serializable;
import jakarta.persistence.*;

@Entity
@Table(name="albun_detalles")
public class AlbunDetalle implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Integer detalle_id;

    private String cancion; // Representa 'CancionNom' del SQL
    private Double duracion;

    @ManyToOne
    @JoinColumn(name="albun_id", nullable=false)
    private Albun albun;

    public AlbunDetalle() {}

    public Integer getDetalle_id() { return detalle_id; }
    public void setDetalle_id(Integer detalle_id) { this.detalle_id = detalle_id; }
    public String getCancion() { return cancion; }
    public void setCancion(String cancion) { this.cancion = cancion; }
    public Double getDuracion() { return duracion; }
    public void setDuracion(Double duracion) { this.duracion = duracion; }
    public Albun getAlbun() { return albun; }
    public void setAlbun(Albun albun) { this.albun = albun; }
}