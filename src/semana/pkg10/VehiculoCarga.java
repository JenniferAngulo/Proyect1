/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package semana.pkg10;

/**
 *
 * @author Usuario
 */
public class VehiculoCarga implements Vehiculo{
    private double capacidadeToneladas;

    public VehiculoCarga(double capacidadeToneladas) {
        this.capacidadeToneladas = capacidadeToneladas;
    }

    public double getCapacidadeToneladas() {
        return capacidadeToneladas;
    }

    public void setCapacidadeToneladas(double capacidadeToneladas) {
        this.capacidadeToneladas = capacidadeToneladas;
    }

    @Override
    public double calcularCapacidad() {
        return capacidadeToneladas;
    }
    
    
    
}
