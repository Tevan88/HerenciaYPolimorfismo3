/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package herenciapolimorfismoejercicio3;

/**
 *
 * @author Esteban
 */
public class EmpleadoPlanta extends Empleado{
    private double sueldoBase;
    private int antiguedadAnios;

    //Constructor

    public EmpleadoPlanta(String nombre, int id, double sueldoBase, int antiguedadAnios) {
        super(nombre, id);
        this.sueldoBase = sueldoBase;
        this.antiguedadAnios = antiguedadAnios;
    }

    
    //Implementacion del metodo calcularSueldo de la superclase 
    @Override
    public double calcularSueldo() {
        return sueldoBase + (antiguedadAnios * 100);        
    }

    @Override
    public String toString() {
        return "EmpleadoPlanta{" + "sueldoBase=" + sueldoBase + ", antiguedadAnios=" + antiguedadAnios + '}';
    }

    public int getAntiguedadAnios() {
        return antiguedadAnios;
    }
    

    
    

  
    
    
}
