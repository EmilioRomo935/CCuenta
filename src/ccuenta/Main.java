/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ccuenta;

/**
 *
 * @author emilioromo147
 */
public class Main {
    public static void main(String[] args) {

        // Cuenta Corriente → abono del 5%
        CCuentaCorriente corriente = new CCuentaCorriente(
                "Juan Pérez", "111-222", 5000, 5
        );

        // Cuenta Ahorro → cuota de mantenimiento $150
        CCuentaAhorro ahorro = new CCuentaAhorro(
                "María López", "333-444", 8000, 150
        );

        // PRUEBAS
        System.out.println("\n--- Prueba Cuenta Corriente ---");
        corriente.ingresar(12000);   // genera abono automático
        corriente.retirar(2000);
        System.out.println(corriente.toString());

        System.out.println("\n--- Prueba Cuenta Ahorro ---");
        ahorro.ingresar(1000);
        ahorro.cobrarMantenimiento();
        ahorro.retirar(500);
        System.out.println(ahorro.toString());
    }
}
