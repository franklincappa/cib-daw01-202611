package pe.edu.demo.clientes.exception;

// Se lanza cuando un id no existe en la base de datos -> la API responde 404
public class RecursoNoEncontradoException extends RuntimeException {

    public RecursoNoEncontradoException(String mensaje) {
        super(mensaje);
    }
}
