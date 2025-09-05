package Core2.Core2Java.clases;
import java.util.ArrayList;
import java.util.Random;

public class CuentaBancaria {
    private double saldo;
    private Persona titular;
    private int numeroCuenta;
    private static ArrayList<CuentaBancaria> listaDeCuentasBancarias = new ArrayList<>();

    public CuentaBancaria(double saldo, Persona titular){
        this.saldo = saldo;
        this.titular = titular;
        Random random = new Random();
        this.numeroCuenta = random.nextInt(900000) + 100000;
        listaDeCuentasBancarias.add(this);
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public Persona getTitular() {
        return titular;
    }

    public void setTitular(Persona titular) {
        this.titular = titular;
    }

    public int getNumeroCuenta() {
        return numeroCuenta;
    }

    public void setNumeroCuenta(int numeroCuenta) {
        this.numeroCuenta = numeroCuenta;
    }

    public static ArrayList<CuentaBancaria> getListaDeCuentasBancarias() {
        return listaDeCuentasBancarias;
    }

    public static void setListaDeCuentasBancarias(ArrayList<CuentaBancaria> listaDeCuentasBancarias) {
        CuentaBancaria.listaDeCuentasBancarias = listaDeCuentasBancarias;
    }
    
    public void depositar(double monto){
        saldo += monto;
        System.out.println("Se ha depositado: $" + monto + ". a la cuenta.");
    }

    public void retirar(double monto){
        if (saldo >= monto){
            saldo -= monto;
            System.out.println("Se ha retirado: $" + monto + ". Su nuevo saldo es: $" + this.saldo + ".");
        }
        else{
            System.out.println("El retiro ha fallado, saldo insuficiente.");
        }
    }

    public void despliegaInformacion(){
        System.out.println("Titular: " + titular);
        System.out.println("Saldo: " + saldo);
        System.out.println("Numero de cuenta: " + numeroCuenta);
    }

    public static void despliegaInformacionDeTodasLasCuentas(){
        for(CuentaBancaria cuentasBancarias : listaDeCuentasBancarias){
            cuentasBancarias.despliegaInformacion();
        }
    }
}

