package Primeros_ejerciciosPOO.Ejercicio1;

import java.util.Scanner;

public class Triangulo {

    private double LadoSuelo;
    private double LadoIzquierdo;
    private double LadoDobleIzquierdo;

    public Triangulo(){
        LadoSuelo = 33;
        LadoIzquierdo = 67;
        LadoDobleIzquierdo = 555;
    }

    public Triangulo(double a, double b, double c){
        LadoSuelo = a;
        LadoIzquierdo = b;
        LadoDobleIzquierdo = c;
    }

    public double getLadoSuelo(){
        return LadoSuelo;
    }
    public double getLadoIzquierdo() {
        return LadoIzquierdo;
    }
    public double getLadoDobleIzquierdo() {
        return LadoDobleIzquierdo;
    }

    public void setLadoSuelo(double NuevoLadoDelSuelo){
        this.LadoSuelo=NuevoLadoDelSuelo;
    }
    public void setLadoIzquierdo(double NuevoLadoIzquierdo) {
        this.LadoIzquierdo=NuevoLadoIzquierdo;
    }
    public void setLadoDobleIzquierdo(double NuevoLadoDobleIzquierdo) {
        this.LadoDobleIzquierdo=NuevoLadoDobleIzquierdo;
    }

}

