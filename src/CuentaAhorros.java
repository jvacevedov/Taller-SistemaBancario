public class CuentaAhorros extends CuentaBancaria{
  private double tasaInteresMensual;
  private double saldoMinimo;

    public CuentaAhorros(String titular, String numeroCuenta, double saldo, double tasaInteresMensual, double saldoMinimo) {
        super(titular, numeroCuenta, saldo);
        this.tasaInteresMensual = tasaInteresMensual;
        this.saldoMinimo = saldoMinimo;
    }
    @Override
    public String describir(){
        return super.describir() + String.format( "| Tasa mensual: %.2f%%", tasaInteresMensual );
    }

    @Override
    public double calcularComision(){
        return (getSaldo() >= saldoMinimo) ? 0.0 : 12000.0;
    }

    public void realizarRetiro(double monto){
        setSaldo(getSaldo()-monto);
    }
    public void realizarRetiro(double monto, boolean esUrgente){
        double saldoCalculado = getSaldo()-monto;
        if (saldoCalculado < saldoMinimo){
            if (esUrgente){
                setSaldo(saldoCalculado-calcularComision());
            }
            else{
                System.out.println("El retiro no es posible, esta por debajo del saldo mínimo!");
            }
        } else{
            setSaldo(saldoCalculado);
        }
    }

    public double calcularInteresDelMes(){
        return getSaldo()*tasaInteresMensual/100;
    }


}
