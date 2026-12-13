

package Primeros_ejerciciosPOO.Ejercicio2;

public class Círculo {

    private double radio;

    public Círculo(){
        radio=10;
    }

    public double getRadio(){
        return radio;
    }

    public double diámetro(){
        return radio*2;
    }

    public double perímetro(){
        return radio*(2*Math.PI);
    }

    public double área(){
        return Math.pow(radio, 2)*Math.PI;
    }

}
