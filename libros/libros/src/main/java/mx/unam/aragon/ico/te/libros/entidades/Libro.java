package mx.unam.aragon.ico.te.libros.entidades;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.math.BigDecimal;

@Entity
public class Libro {
    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY )
    private Integer id;
    private String titulo;
    private String autor;
    @JsonProperty("editorial")
    private String Editorial;
    private String correoEditorial;
    private BigDecimal precio;
    private String genero;

    public Libro() {
    }

    public Libro(Integer id, String titulo, String autor, String editorial, String correoEditorial, BigDecimal precio, String genero) {
        this.id = id;
        this.titulo = titulo;
        this.autor = autor;
        Editorial = editorial;
        this.correoEditorial = correoEditorial;
        this.precio = precio;
        this.genero = genero;
    }


    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public String getEditorial() {
        return Editorial;
    }

    public void setEditorial(String editorial) {
        Editorial = editorial;
    }

    public String getCorreoEditorial() {
        return correoEditorial;
    }

    public void setCorreoEditorial(String correoEditorial) {
        this.correoEditorial = correoEditorial;
    }

    public BigDecimal getPrecio() {
        return precio;
    }

    public void setPrecio(BigDecimal precio) {
        this.precio = precio;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    @Override
    public String toString() {
        return "Libro{" +
                "id=" + id +
                ", titulo='" + titulo + '\'' +
                ", autor='" + autor + '\'' +
                ", Editorial='" + Editorial + '\'' +
                ", correoEditorial='" + correoEditorial + '\'' +
                ", precio=" + precio +
                ", genero='" + genero + '\'' +
                '}';
    }
}
