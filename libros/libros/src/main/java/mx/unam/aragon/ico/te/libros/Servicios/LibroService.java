package mx.unam.aragon.ico.te.libros.Servicios;
import mx.unam.aragon.ico.te.libros.entidades.Libro;
import mx.unam.aragon.ico.te.libros.excepciones.LibroNotFoundException;
import mx.unam.aragon.ico.te.libros.repositorios.LibroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class LibroService {
    @Autowired
    private LibroRepository libroRepository;
    public List<Libro> obtenerTodos() {
        return libroRepository.findAll();
    }
    public Libro obtenerPorId(Integer id) {
        return libroRepository.findById(id)
                .orElseThrow(() -> new LibroNotFoundException(id));
    }
    public Libro guardar(Libro libro) {
        return libroRepository.save(libro);
    }
    public Libro actualizar(Integer id, Libro libroNuevo) {
        Libro libroExistente = obtenerPorId(id);

        libroExistente.setTitulo(libroNuevo.getTitulo());
        libroExistente.setAutor(libroNuevo.getAutor());
        libroExistente.setEditorial(libroNuevo.getEditorial());
        libroExistente.setCorreoEditorial(libroNuevo.getCorreoEditorial());
        libroExistente.setPrecio(libroNuevo.getPrecio());
        libroExistente.setGenero(libroNuevo.getGenero());

        return libroRepository.save(libroExistente);
    }
    public Libro actualizarParcial(Integer id, Libro libroNuevo) {
        Libro libroExistente = obtenerPorId(id);

        if (libroNuevo.getTitulo()          != null) libroExistente.setTitulo(libroNuevo.getTitulo());
        if (libroNuevo.getAutor()           != null) libroExistente.setAutor(libroNuevo.getAutor());
        if (libroNuevo.getEditorial()       != null) libroExistente.setEditorial(libroNuevo.getEditorial());
        if (libroNuevo.getCorreoEditorial() != null) libroExistente.setCorreoEditorial(libroNuevo.getCorreoEditorial());
        if (libroNuevo.getPrecio()          != null) libroExistente.setPrecio(libroNuevo.getPrecio());
        if (libroNuevo.getGenero()          != null) libroExistente.setGenero(libroNuevo.getGenero());

        return libroRepository.save(libroExistente);
    }
    public void eliminar(Integer id) {
        obtenerPorId(id);
        libroRepository.deleteById(id);
    }
}