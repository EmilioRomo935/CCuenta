/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ccuenta;

/**
 *
 * @author emilioromo147
 */
public class CCuentaCorriente extends CCuenta {

    private double abono;  // porcentaje a bonificar, solo lectura

    public CCuentaCorriente(String nombre, String cuenta, double saldo, double abono) {
        super(nombre, cuenta, saldo);
        this.abono = abono;
    }

    public double getAbono() {
        return abono;
    }

    @Override
    public void ingresar(double cantidad) {
        super.ingresar(cantidad);

        if (cantidad > 10000) {
            double bono = cantidad * (abono / 100.0);
            saldo += bono;
            System.out.println("Depósito mayor a $10,000. Bono aplicado: $" + bono);
        }
    }

    @Override
    public String toString() {
        return super.toString() +
               "\nTipo: Cuenta Corriente" +
               "\nPorcentaje de Abono: " + abono + "%";
    }
}

