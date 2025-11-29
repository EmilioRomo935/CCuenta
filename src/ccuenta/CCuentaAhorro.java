/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ccuenta;

/**
 *
 * @author emilioromo147
 */
public class CCuentaAhorro extends CCuenta {

    private double cuotaMantenimiento;

    public CCuentaAhorro(String nombre, String cuenta, double saldo, double cuotaMantenimiento) {
        super(nombre, cuenta, saldo);
        this.cuotaMantenimiento = cuotaMantenimiento;
    }

    public void cobrarMantenimiento() {
        System.out.println("Cobrando cuota de mantenimiento de $" + cuotaMantenimiento);
        retirar(cuotaMantenimiento);
    }

    @Override
    public String toString() {
        return super.toString() +
               "\nTipo: Cuenta de Ahorro" +
               "\nCuota de Mantenimiento: $" + cuotaMantenimiento;
    }
}
