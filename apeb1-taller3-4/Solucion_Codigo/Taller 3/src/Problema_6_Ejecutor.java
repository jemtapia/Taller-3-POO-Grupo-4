/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author User
 */



class Profesor {
    private String nombre;
    private String apellido;
    private double sueldoBasico;
    private double sueldoTotal;
    private String cedula;

    public Profesor() {}

    public Profesor(String nom, String ape, double sueldo, String ced) {
        this.nombre = nom;
        this.apellido = ape;
        this.sueldoBasico = sueldo;
        this.cedula = ced;
    }

    public void calcularSueldoTotal() {
        this.sueldoTotal = this.sueldoBasico + (this.sueldoBasico * 0.20);
    }

    @Override
    public String toString() {
        return "Profesor{" + "nombre=" + nombre + ", apellido=" + apellido + 
               ", cedula=" + cedula + ", sueldoBasico=" + sueldoBasico + 
               ", sueldoTotal=" + sueldoTotal + '}';
    }
}

public class Problema_6_Ejecutor {
    public static void main(String[] args) {
        // 1. Crear el objeto
        Profesor prof1 = new Profesor("Juan", "Perez", 1000.0, "1102233445");
        
        // 2. Calcular el sueldo total
        prof1.calcularSueldoTotal();
        
        // 3. Imprimir (Shift + F6 para ejecutar este archivo)
        System.out.println("DATOS DEL PROFESOR:");
        System.out.println(prof1.toString());
    }
}