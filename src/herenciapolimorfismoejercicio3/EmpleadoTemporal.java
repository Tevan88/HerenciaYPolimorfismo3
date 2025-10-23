/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package herenciapolimorfismoejercicio3;

/**
 *
 * @author Esteban
 */
public class EmpleadoTemporal extends Empleado {
    private double sueldoPorHora;
    private int horasTrabajadas;

    
    //Constructor
    public EmpleadoTemporal(String nombre, int id, double sueldoPorHora, int horasTrabajadas) {
        super(nombre, id);
        this.sueldoPorHora = sueldoPorHora;
        this.horasTrabajadas = horasTrabajadas;
    }

    
    //Implementacion del metodo calcularSueldo de la superclase 
    @Override
    public double calcularSueldo() {
        return sueldoPorHora * horasTrabajadas;
    }

    @Override
    public String toString() {
        return "EmpleadoTemporal{" + "sueldoPorHora=" + sueldoPorHora + ", horasTrabajadas=" + horasTrabajadas + '}';
    }

   //Getters

    public double getSueldoPorHora() {
        return sueldoPorHora;
    }

    public int getHorasTrabajadas() {
        return horasTrabajadas;
    }
    
    
    
}
