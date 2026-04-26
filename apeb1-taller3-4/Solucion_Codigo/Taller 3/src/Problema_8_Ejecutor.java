/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author User
 */


import java.util.Random;

class Cheque {
    private String nombreCliente;
    private String nombreBanco;
    private double valorCheque;
    private double comisionBanco;

    public Cheque(String nombreCliente, String nombreBanco, double valorCheque) {
        this.nombreCliente = nombreCliente;
        this.nombreBanco = nombreBanco;
        this.valorCheque = valorCheque;
    }

    public void calcularComision() {
        this.comisionBanco = this.valorCheque * 0.00003;
    }

    @Override
    public String toString() {
        return "CHEQUE [Cliente: " + nombreCliente + 
               " | Banco: " + nombreBanco + 
               " | Valor: $" + valorCheque + 
               " | Comisión (0.003%): $" + comisionBanco + "]";
    }
}

public class Problema_8_Ejecutor {
    public static void main(String[] args) {
        Random ran = new Random();
        
        double valorAleatorio = 100 + (10000 - 100) * ran.nextDouble();
        
        Cheque miCheque = new Cheque("Luis Armijos", "Banco de Loja", valorAleatorio);
        
        miCheque.calcularComision();
        
        System.out.println("--- GESTIÓN DE CHEQUES ---");
        System.out.println(miCheque.toString()); 
    }
}