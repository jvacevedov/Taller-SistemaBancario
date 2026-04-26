public class CuentaInversion extends CuentaBancaria {
    private double tasaAnual;
    private int plazoMeses;
    private double penalizacionRetiroAnticipado;

    public CuentaInversion(String titular, String numeroCuenta, double saldo, double tasaAnual, int plazoMeses, double penalizacionRetiroAnticipado) {
        super(titular, numeroCuenta, saldo);
        this.tasaAnual = tasaAnual;
        this.plazoMeses = plazoMeses;
        this.penalizacionRetiroAnticipado = penalizacionRetiroAnticipado;
    }
    @Override
    public String describir(){
        return super.describir() + String.format( "| Plazo meses: %d · Tasa anual: %.2f%%", plazoMeses,tasaAnual);
    }
    @Override
    public double calcularComision(){
        return penalizacionRetiroAnticipado;
    }

    @Override
    public void realizarRetiro(double monto) {
        setSaldo(getSaldo()-monto-penalizacionRetiroAnticipado);
    }
    public double calcularComision(int mesesTranscurridos){
        return (mesesTranscurridos >= plazoMeses) ? 0.0 : penalizacionRetiroAnticipado;
    }
}
