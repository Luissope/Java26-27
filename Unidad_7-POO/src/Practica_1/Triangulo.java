package Practica_1;

public class Triangulo {

    private Punto primerTriangulo;
    private Punto segundoTriangulo;
    private Punto tercerTriangulo;

    public Triangulo(){
        primerTriangulo = new Punto(1 ,5);
        segundoTriangulo = new Punto(9, 7);
        tercerTriangulo = new Punto(5, 2);
    }

    public Triangulo(Punto triangulouno, Punto triangulodos, Punto triangulotres){
        primerTriangulo = triangulouno;
        segundoTriangulo = triangulodos;
        tercerTriangulo = triangulotres;
    }

    public Triangulo(double t1, double t2, double t3, double t4, double t5, double t6){
        primerTriangulo = new Punto(t1, t2);
        segundoTriangulo = new Punto(t3, t4);
        tercerTriangulo = new Punto(t5, t6);
    }

    public Punto getPrimerTriangulo() {
        return primerTriangulo;
    }
    public Punto getSegundoTriangulo() {
        return segundoTriangulo;
    }
    public Punto getTercerTriangulo() {
        return tercerTriangulo;
    }

    public double calcularDistanciaDesde(Punto trincalo){
        return primerTriangulo.calcularDistanciaDesde(trincalo);
    }

    public double calcularArea(){
        return (primerTriangulo.getUno()*primerTriangulo.getDos())/2;
    }

    public double calcularPerimetro(){
        return segundoTriangulo.getUno()+ segundoTriangulo.getUno()+primerTriangulo.getUno();
    }


}
