public class CuentaCorriente extends CuentaBancaria {
    private double comisionPorTransaccion;
    private double limiteSOBREGIRO;

    public CuentaCorriente(double comisionPorTransaccion, double limiteSOBREGIRO) {
        this.comisionPorTransaccion = comisionPorTransaccion;
        this.limiteSOBREGIRO = limiteSOBREGIRO;
    }

    public CuentaCorriente(String titular, String numeroCuenta, double saldo, double comisionPorTransaccion, double limiteSOBREGIRO) {
        super(titular, numeroCuenta, saldo);
        this.comisionPorTransaccion = comisionPorTransaccion;
        this.limiteSOBREGIRO = limiteSOBREGIRO;
    }
    @Override
    public String describir(){
        return super.describir() + String.format( "| Comisión por transacción: %.2f", comisionPorTransaccion );
    }
    @Override
    public double calcularComision(){
        return comisionPorTransaccion;
    }
    @Override
    public void realizarRetiro(double monto) {
        double saldoCalculado = getSaldo() - monto;
        if (saldoCalculado < limiteSOBREGIRO){
            System.out.println("El retiro no es posible, supera el limite de sobregiro!");
        }
        else {
            setSaldo(saldoCalculado - comisionPorTransaccion);
        }
    }
}
