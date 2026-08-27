import java.io.FileWriter;
import java.io.IOException;

public class RegistroAuditoriaBancaria implements AutoCloseable {

    private FileWriter archivo;

    public RegistroAuditoriaBancaria(String nombreArchivo) throws IOException {
        archivo = new FileWriter(nombreArchivo, true);
        archivo.write("Inicio de auditoria\n");
    }

    public void registrarTransaccion(String mensaje) throws IOException {
        archivo.write(mensaje);
        archivo.write("\n");
    }

    @Override
    public void close() throws IOException {
        archivo.write("Fin de auditoria\n");
        archivo.close();
        System.out.println("El archivo de auditoria se cerro correctamente.");
    }
}