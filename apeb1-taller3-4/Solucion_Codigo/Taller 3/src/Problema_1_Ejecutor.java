/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author User
 */
import java.util.Random;

class Terreno {
    public int ancho;
    public int largo;
    public double valorMetroCuadrado;
    public double area;
    public double costoTerreno;

    public Terreno(int ancho, int largo, double valorMetroCuadrado) {
        this.ancho = ancho;
        this.largo = largo;
        this.valorMetroCuadrado = valorMetroCuadrado;
    }

    public void calcularAreaTerreno() {
        this.area = this.ancho * this.largo;
    }

    public void calcularCostoTerreno() {
        this.costoTerreno = this.valorMetroCuadrado * this.area;
    }

    @Override
    public String toString() {
        return "Terreno{" +
                "ancho=" + ancho +
                ", largo=" + largo +
                ", valorMetroCuadrado=" + valorMetroCuadrado +
                ", area=" + area +
                ", costoTerreno=" + costoTerreno +
                '}';
    }
}

public class Problema_1_Ejecutor {
    public static void main(String[] args) {
        Random ale = new Random();

        int ancho = ale.nextInt(4);
        int largo = ale.nextInt(4);
        double valorMetroCuadrado = ale.nextDouble() * 4;

        Terreno terr1 = new Terreno(ancho, largo, valorMetroCuadrado);

        terr1.calcularAreaTerreno();
        terr1.calcularCostoTerreno();

        System.out.println(terr1);
    }
}