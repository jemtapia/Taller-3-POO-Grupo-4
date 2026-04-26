/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author User
 */
class Celular {
    private String sistemaOperativo;
    private String tamañoPantalla;
    private double costoInicial;
    private double ivaPorcentaje;
    private double ivaCosto;
    private double costoFinal;
    private String direccionMac;
    private String informacionImei;

    public Celular() {
    }

    public Celular(String so, String tam, double costo, double ivaP, String mac, String imei) {
        this.sistemaOperativo = so;
        this.tamañoPantalla = tam;
        this.costoInicial = costo;
        this.ivaPorcentaje = ivaP;
        this.direccionMac = mac;
        this.informacionImei = imei;
    }

    public void calcularCostoFinal() {
        this.ivaCosto = this.costoInicial * (this.ivaPorcentaje / 100);
        this.costoFinal = this.costoInicial + this.ivaCosto;
    }


    @Override
    public String toString() {
        return "Celular{" + "SO=" + sistemaOperativo + ", Pantalla=" + tamañoPantalla 
                + ", Costo Inicial=" + costoInicial + ", IVA=" + ivaPorcentaje 
                + "%, IVA total=" + ivaCosto + ", Costo Final=" + costoFinal 
                + ", MAC=" + direccionMac + ", IMEI=" + informacionImei + '}';
    }
}


public class Problema_4_Ejecutor {
    public static void main(String[] args) {

        Celular cel1 = new Celular("iOS", "6.1 pulgadas", 900.0, 12.0, "00:1A:2B:3C", "987654321");

        cel1.calcularCostoFinal();

        System.out.println("Resultado: " + cel1.toString());
    }
}