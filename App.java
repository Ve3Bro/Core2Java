package Core2.Core2Java;

import Core2.Core2Java.clases.CuentaBancaria;
import Core2.Core2Java.clases.Persona;

public class App {
    public static void main(String[] args) {
        Persona persona1 = new Persona("Javier", 31);
        Persona persona2 = new Persona("Gulliver", 27);
        Persona persona3 = new Persona("LeBron", 40);
        
        CuentaBancaria cuentaBancaria1 = new CuentaBancaria(300000, persona1);
        CuentaBancaria cuentaBancaria2 = new CuentaBancaria(70000, persona2);
        CuentaBancaria cuentaBancaria3 = new CuentaBancaria(5263000, persona3);

        cuentaBancaria3.retirar(30000);
        cuentaBancaria2.depositar(30000);
        cuentaBancaria1.retirar(300000);
        cuentaBancaria1.depositar(600000);

        System.out.println("Saldo Javier: $" + cuentaBancaria1.getSaldo());
        System.out.println("Saldo Gulliver: $" + cuentaBancaria2.getSaldo());
        System.out.println("Saldo LeBron: $" + cuentaBancaria3.getSaldo());

        CuentaBancaria.despliegaInformacionDeTodasLasCuentas();
    }
}
