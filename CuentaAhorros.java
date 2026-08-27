public class CuentaAhorros extends CuentaBancaria {

    private final double tasaInteres;

    public CuentaAhorros(String numeroCuenta, String titular, double saldoInicial, double tasaInteres) {
        super(numeroCuenta, titular, saldoInicial);
        this.tasaInteres = tasaInteres;
    }

    @Override
    public boolean retirar(double monto) {
        if (monto <= 0) {
            return false;
        }
        if (getSaldo() >= monto) {
            modificarSaldo(-monto);
            return true;
        }
        return false;
    }

    @Override
    public void aplicarComisionMensual() {
        double comision = 5.0;
        double interes = getSaldo() * tasaInteres;

        double saldoProyectado = getSaldo() + interes - comision;
        double saldoFinal = Math.max(saldoProyectado, 0);

        modificarSaldo(saldoFinal - getSaldo());
    }
}