/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package nominaempleado;

/**
 *
 * @author LITHRZ
 */
public class Empleado {
    private String nombre;
    private String apellido;
    private double salarioMensual;
    
    //Construcctor
    public Empleado(String nombre, String apellido, double salarioMensual) {
        this.nombre = nombre;
        this.apellido = apellido;
        setSalarioMensual(salarioMensual);
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public double getSalarioMensual() {
        return salarioMensual;
    }

    public void setSalarioMensual(double salarioMensual) {
        if (salarioMensual < 0){
            this.salarioMensual = 8500.00;
        }else{
            this.salarioMensual = salarioMensual;
        }
    }
    
    public void imprimirInformacion(int numEmpleado){
        System.out.println("\n#### Datos del Empleado No. " + numEmpleado + " ####\n");
        System.out.println("Nombre completo: " + nombre + " " + apellido);
        System.out.println("Salario mensual: " + salarioMensual);
    } 
}
