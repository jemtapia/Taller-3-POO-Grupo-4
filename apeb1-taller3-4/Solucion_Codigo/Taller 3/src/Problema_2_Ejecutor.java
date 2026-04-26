/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author User
 */
class EquivalenteHoras {
    public int horas;
    public int minutos;
    public int segundos;
    public int dias;

    public EquivalenteHoras() {
    }

    public EquivalenteHoras(int horas) {
        this.horas = horas;
    }

    public void calcularEquivalentes() {
        this.minutos = this.horas * 60;
        this.segundos = this.horas * 3600;
        this.dias = this.horas / 24;
    }

    @Override
    public String toString() {
        return "EquivalenteHoras{" + "horas=" + horas + ", minutos=" + minutos 
                + ", segundos=" + segundos + ", dias=" 
                + dias + '}';
    }
}
public class Problema_2_Ejecutor {
    public static void main(String[] args) {    
        EquivalenteHoras eq1 = new EquivalenteHoras(72);
        
        eq1.calcularEquivalentes();
        
        System.out.println("Eq1: " + eq1);
    }
}