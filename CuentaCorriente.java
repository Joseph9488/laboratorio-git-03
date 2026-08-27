public class CuentaCorriente extends CuentaBancaria {
    private final double cupoSobregiro;
    private final double comisionSobregiro;

    public CuentaCorriente(String numeroCuenta, String titular, double saldoInicial, double cupoSobregiro, double comisionSobregiro) {
        super(numeroCuenta, titular, saldoInicial);
        this.cupoSobregiro = cupoSobregiro;
        this.comisionSobregiro = comisionSobregiro;
    }

    @Override
    public boolean retirar(double monto) {
        if (monto <= 0) {
            return false;
        }
        double saldoDisponible = getSaldo() + cupoSobregiro;
        if (saldoDisponible >= monto) {
            modificarSaldo(-monto);
            return true;
        }
        return false;
    }

    @Override
    public void aplicarComisionMensual() {
        if (getSaldo() < 0) {
            double mora = Math.abs(getSaldo()) * comisionSobregiro;
            modificarSaldo(-mora);
        }
    }
}