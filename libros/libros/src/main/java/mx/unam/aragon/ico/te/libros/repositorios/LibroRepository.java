package mx.unam.aragon.ico.te.libros.repositorios;

import mx.unam.aragon.ico.te.libros.entidades.Libro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LibroRepository extends JpaRepository<Libro, Integer> {

}