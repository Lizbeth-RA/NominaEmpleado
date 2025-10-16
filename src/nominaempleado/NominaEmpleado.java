/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package nominaempleado;

import java.util.Scanner;

/**
 *
 * @author LITHRZ
 */
public class NominaEmpleado {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        
        //primer empleado
        System.out.println("Escribe los datos del primer Empleado: ");
        System.out.print("Nombre del empleado: ");
        String nombre1 = entrada.nextLine();
        System.out.print("Apellido: ");
        String apellido1 = entrada.nextLine();
        System.out.print("Salario Mensual: ");
        double salarioMensual1 = entrada.nextDouble();
        entrada.nextLine();
        
        System.out.println("\nEscribe los datos del segundo Empleado: ");
        System.out.print("Nombre del empleado: ");
        String nombre2 = entrada.nextLine();
        System.out.print("Apellido: ");
        String apellido2 = entrada.nextLine();
        System.out.print("Salario Mensual: ");
        double salarioMensual2 = entrada.nextDouble();
        entrada.nextLine();
        
        Empleado empleado1 = new Empleado(nombre1, apellido1, salarioMensual1);
        empleado1.imprimirInformacion(1);
        
        Empleado empleado2 = new Empleado(nombre2, apellido2, salarioMensual2);
        empleado2.imprimirInformacion(2);
        
    }
    
}
