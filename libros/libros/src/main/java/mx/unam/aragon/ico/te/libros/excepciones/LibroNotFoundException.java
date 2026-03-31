package mx.unam.aragon.ico.te.libros.excepciones;

public class LibroNotFoundException extends RuntimeException {

    public LibroNotFoundException(int id) {
        super("No se encontró el libro con id: " + id);
    }
}