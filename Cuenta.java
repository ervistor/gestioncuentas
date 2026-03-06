package gestioncuentas;

/**
 * Clase que representa una cuenta bancaria.
 * @author Victorrrrrrrrrrr
 * @version 1.0
 *
 */
public class Cuenta {

    private String titular;
    private double saldo;

    public Cuenta() {
        this.saldo = 0;
    }
    public void ingresar(double cantidad) {
        this.saldo += cantidad;
    }
    public void retirar(double cantidad) {
        this.saldo -= cantidad;
    }

    public double calcularSaldoFinal() {
        return saldo;
    }

    public String getTitular() {
        return titular;
    }

    public void setTitular(String titular) {
        this.titular = titular;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }


    public void mostrarDatos() {
        System.out.println("Titular: " + titular);
        System.out.println("Saldo: " + saldo);
    }

    public boolean retirarConControl(double cantidad) {
        if (cantidad <= saldo) {
            saldo -= cantidad;
            return true;
        } else {
            return false;
        }
    }
}
