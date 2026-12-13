package Practica_1;

public class Punto {

    private double uno;
    private double dos;

    public Punto(){
        uno=10;
        dos=20;
    }

    public Punto(double otrouno, double otrodos){
        uno=otrouno;
        dos=otrodos;
    }

    public double getUno() {
        return uno;
    }
    public double getDos() {
        return dos;
    }

    public double calcularDistanciaDesde (Punto num){
        double unouno = num.uno;
        double dosdos = num.dos;
        return dosdos - unouno;
    }

    @Override
    public String toString() {
        return uno + " y " + dos;
    }

}
