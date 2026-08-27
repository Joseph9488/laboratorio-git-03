public abstract class CuentaBancaria {

    private final String numeroCuenta;
    private String titular;
    private double saldo;

    public CuentaBancaria(String numeroCuenta, String titular, double saldoInicial) {
        this.numeroCuenta = numeroCuenta;
        this.titular = titular;
        this.saldo = saldoInicial;
    }

    public String getNumeroCuenta() {
        return numeroCuenta;
    }

    public String getTitular() {
        return titular;
    }

    public double getSaldo() {
        return saldo;
    }

    protected void modificarSaldo(double cantidad) {
        saldo += cantidad;
    }

    public void depositar(double monto) {
        if (monto <= 0) {
            throw new IllegalArgumentException("El monto debe ser mayor que cero.");
        }

        saldo += monto;
    }

    public abstract boolean retirar(double monto);

    public abstract void aplicarComisionMensual();

    @Override
    public String toString() {
    return String.format("Cuenta[%s] Titular: %s - Saldo: %.2f",
            numeroCuenta, titular, saldo);
    }
}