package com.example.demo.entity;
import java.io.Serializable;
import java.time.LocalDate;
import jakarta.persistence.*;
import org.springframework.format.annotation.DateTimeFormat;

@Entity
@Table(name="albunes")
public class Albun implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Integer albun_id;
    private String titulo; // AlbunTit
    
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate fechaLanzamiento; // AlbunFec
    
    private Double precio;
    private String tipo;
    private Integer stock;

    @ManyToOne
    @JoinColumn(name="cantante_id", nullable=false)
    private Cantante cantante;

    @ManyToOne
    @JoinColumn(name="genero_id", nullable=false)
    private Genero genero;

    @ManyToOne
    @JoinColumn(name="pais_id", nullable=false)
    private Pais pais;

    public Albun() {}
    // Getters y Setters completos
    public Integer getAlbun_id() { return albun_id; }
    public void setAlbun_id(Integer albun_id) { this.albun_id = albun_id; }
    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }
    public LocalDate getFechaLanzamiento() { return fechaLanzamiento; }
    public void setFechaLanzamiento(LocalDate fechaLanzamiento) { this.fechaLanzamiento = fechaLanzamiento; }
    public Double getPrecio() { return precio; }
    public void setPrecio(Double precio) { this.precio = precio; }
    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }
    public Integer getStock() { return stock; }
    public void setStock(Integer stock) { this.stock = stock; }
    public Cantante getCantante() { return cantante; }
    public void setCantante(Cantante cantante) { this.cantante = cantante; }
    public Genero getGenero() { return genero; }
    public void setGenero(Genero genero) { this.genero = genero; }
    public Pais getPais() { return pais; }
    public void setPais(Pais pais) { this.pais = pais; }
}