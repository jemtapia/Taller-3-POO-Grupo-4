/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author User
 */
class CandidatoPresidencial {
    private String nombre;
    private int edad;
    private String partidoPolitico;
    private String planGobierno;
    private int numPropuestas;
    
    public CandidatoPresidencial(String nombre, String partidoPolitico) {
        this.nombre = nombre;
        this.partidoPolitico = partidoPolitico;
        this.edad = 0; 
    }

    public CandidatoPresidencial(String nombre, int edad, String partidoPolitico, String planGobierno, int numPropuestas) {
        this.nombre = nombre;
        this.edad = edad;
        this.partidoPolitico = partidoPolitico;
        this.planGobierno = planGobierno;
        this.numPropuestas = numPropuestas;
    }

    public boolean cumpleEdadMinima() {
        return this.edad >= 35;
    }

    @Override
    public String toString() {
        String cumple = cumpleEdadMinima() ? "SÍ cumple" : "NO cumple";
        return "Candidato: " + nombre + " | Partido: " + partidoPolitico + 
               " | Edad: " + edad + " | Requisito Edad: " + cumple;
    }
}

public class Problema_10_Ejecutor {
    public static void main(String[] args) {
        CandidatoPresidencial c1 = new CandidatoPresidencial("Juan Pérez", "Partido A");

        CandidatoPresidencial c2 = new CandidatoPresidencial("Maria Lopez", 45, "Partido B", "Plan Salud", 10);
        
        CandidatoPresidencial c3 = new CandidatoPresidencial("Luis Reinoso", 28, "Partido C", "Plan Joven", 5);

        System.out.println("--- LISTA DE ASPIRANTES 2025 ---");
        System.out.println(c1.toString());
        System.out.println(c2.toString());
        System.out.println(c3.toString());
    }
}
