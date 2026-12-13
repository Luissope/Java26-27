package Practica_1;

public class Circulo {

    private Punto primeratributo;
    private double segundoatributo;

    public Circulo(){
        primeratributo= new Punto(6, 7);
        segundoatributo=33;
    }
    public Circulo(double one, double two, double three){
        primeratributo = new Punto(one, two);
        segundoatributo = three;
    }

    public Punto getPrimeratributo() {
        return primeratributo;
    }
    public double getSegundoatributo() {
        return segundoatributo;
    }

    public double calcularDistanciaDesde(Punto punto) {
        return primeratributo.calcularDistanciaDesde(punto);
    }

    public double calcularArea(){
        return Math.PI*(Math.pow(getSegundoatributo(), 2));
    }

    public double calcularPerimetro(){
        return 2*Math.PI*getSegundoatributo();
    }

}
