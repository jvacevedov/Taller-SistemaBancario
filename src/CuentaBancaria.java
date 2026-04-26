public class CuentaBancaria {
    private String titular;
    private String numeroCuenta;
    private double saldo;
    public CuentaBancaria() {
    }
    public CuentaBancaria(String titular, String numeroCuenta, double saldo) {
        this.titular = titular;
        this.numeroCuenta = numeroCuenta;
        this.saldo = saldo;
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

    protected void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public String describir(){
        return String.format("Cuenta: %s · Titular: %s · Saldo: $%.2f",getNumeroCuenta(),getTitular(),getSaldo());
    }
    public double calcularComision() {
        return 0.0;
    }
    public void realizarRetiro(double monto){
        setSaldo(getSaldo()-monto);
    }
}
