import java.io.IOException;

public class Main {
    public static void main(String[] args) throws IOException {

        CuentaAhorros ahorros = new CuentaAhorros("A001", "Juan Perez", 100000.0, 0.02);
        CuentaCorriente corriente = new CuentaCorriente("C001", "Maria Gomez", 50000.0, 200000.0, 0.05);

        try (RegistroAuditoriaBancaria auditoria = new RegistroAuditoriaBancaria("auditoria.txt")) {

            System.out.println("--- Estado inicial ---");
            System.out.println(ahorros);
            System.out.println(corriente);

            System.out.println("\n--- Retiro de ahorros (30000) ---");
            boolean exito1 = ahorros.retirar(30000.0);
            System.out.println("Retiro exitoso: " + exito1);
            auditoria.registrarTransaccion("Cuenta=" + ahorros.getNumeroCuenta() + " | RETIRO | Monto=30000.0 | Saldo=" + ahorros.getSaldo());
            System.out.println(ahorros);

            System.out.println("\n--- Retiro de ahorros que excede saldo (200000) ---");
            boolean exito2 = ahorros.retirar(200000.0);
            System.out.println("Retiro exitoso: " + exito2);

            System.out.println("\n--- Retiro de corriente usando sobregiro (220000) ---");
            boolean exito3 = corriente.retirar(220000.0);
            System.out.println("Retiro exitoso: " + exito3);
            auditoria.registrarTransaccion("Cuenta=" + corriente.getNumeroCuenta() + " | RETIRO | Monto=220000.0 | Saldo=" + corriente.getSaldo());
            System.out.println(corriente);

            System.out.println("\n--- Aplicando comision mensual a ambas cuentas ---");
            ahorros.aplicarComisionMensual();
            auditoria.registrarTransaccion("Comision mensual aplicada a " + ahorros.getNumeroCuenta());
            System.out.println(ahorros);

            corriente.aplicarComisionMensual();
            auditoria.registrarTransaccion("Comision mensual aplicada a " + corriente.getNumeroCuenta());
            System.out.println(corriente);
        }

        System.out.println("\n--- Programa finalizado ---");
    }
}