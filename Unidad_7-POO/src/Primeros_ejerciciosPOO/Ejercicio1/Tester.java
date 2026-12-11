package Primeros_ejerciciosPOO.Ejercicio1;

import java.util.Scanner;

public class Tester {
    public static void main(String[] args) {

        Triangulo triangulo = new Triangulo();

        Scanner leer = new Scanner(System.in);

        System.out.print("Lado de abajo: ");
        double a = leer.nextInt();
        System.out.print("Lado de la izquierda: ");
        double b = leer.nextInt();
        System.out.print("Lado de la derecha: ");
        double c = leer.nextInt();

        System.out.println();

        Triangulo triangula = new Triangulo(a, b, c);

        System.out.println("Getter:");

        System.out.println(triangulo.getLadoSuelo());
        System.out.println(triangulo.getLadoIzquierdo());
        System.out.println(triangulo.getLadoDobleIzquierdo());

        System.out.println();

        System.out.println(triangula.getLadoSuelo());
        System.out.println(triangula.getLadoIzquierdo());
        System.out.println(triangula.getLadoDobleIzquierdo());

        System.out.println();
        System.out.println("Setter: ");

        triangulo.setLadoSuelo(20);
        triangulo.setLadoIzquierdo(40);
        triangulo.setLadoDobleIzquierdo(40);
        System.out.println(triangulo.getLadoSuelo());
        System.out.println(triangulo.getLadoIzquierdo());
        System.out.println(triangulo.getLadoDobleIzquierdo());

        System.out.println();

        triangula.setLadoSuelo(2);
        triangula.setLadoIzquierdo(9);
        triangula.setLadoDobleIzquierdo(2005);
        System.out.println(triangula.getLadoSuelo());
        System.out.println(triangula.getLadoIzquierdo());
        System.out.println(triangula.getLadoDobleIzquierdo());

        System.out.println();

        System.out.println("Perímetro del triángulo: "+triangulo.PerimetroTriangulo());
        System.out.println("Perímetro del triángulo: "+triangula.PerimetroTriangula(a, b, c));

        System.out.println();

        triangulo.AreaTriangulo();
        triangula.AreaTriangula(a, b, c);

    }
}
