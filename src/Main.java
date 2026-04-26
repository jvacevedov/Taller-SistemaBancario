//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        CuentaBancaria[] lista = {
                new CuentaAhorros("Jessica", "A3D45622", 1400000, 1.5, 500000),
                new CuentaCorriente("Cristian", "AD4F5G6H", 5000000, 2000, -300000),
                new CuentaInversion("Marcela", "A2S3D4F5", 6000000, 13, 6, 200000),
        };

        System.out.println("___Información de cuentas Bancarias___");
        for (CuentaBancaria cuenta : lista) {
            System.out.println(cuenta.describir());
        }
        System.out.println("___Información de comision___");
        for (int c =0; c <lista.length;c++){
            System.out.println(lista[c].calcularComision());
        }
        System.out.println("___Realizar retiro___");
        for (CuentaBancaria cuenta : lista) {
            System.out.println("saldo anterior: "+cuenta.getSaldo());
            cuenta.realizarRetiro(500000);
            System.out.println("nuevo saldo: "+cuenta.getSaldo());
        }
// Poder tratar a todas las cuentas como un mismo tipo ayuda a agruparlas y ejecutarlas más fácilmente partiendo desde las cosas que son es común en este caso podemos utilizar un for para leer la información de una lista de cuentas y no llamar una por una
        // si quisieramos agregar otro tipo de cuenta llamada nomina, en main solamente necesitariamos agregarla al array inicial, ya que los metodos empleados en este caso corresponden a la clase padre CuentaBancaria

    }
}