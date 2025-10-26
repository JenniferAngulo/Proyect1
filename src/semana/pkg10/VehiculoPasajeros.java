/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package semana.pkg10;

/**
 *
 * @author Usuario
 */
public class VehiculoPasajeros implements Vehiculo{
    private int numerAsientos;

    public VehiculoPasajeros(int numerAsientos) {
        this.numerAsientos = numerAsientos;
    }

    public int getNumeroAsientos() {
        return numerAsientos;
    }

    public void setNumeroAsientos(int numerAsientos) {
        this.numerAsientos = numerAsientos;
    }

    @Override
    public double calcularCapacidad() {
        return numerAsientos;
    }
    
    
    
}
