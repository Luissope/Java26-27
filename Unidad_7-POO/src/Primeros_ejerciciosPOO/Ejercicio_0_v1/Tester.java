package Primeros_ejerciciosPOO.Ejercicio_0_v1;

import java.util.Scanner;

public class Tester {
    public static void main(String[] args) {

        Scanner leer = new Scanner(System.in);
        System.out.print("Dime la longitud del array: ");
        int longitud = leer.nextInt();

        OperacionesArrayv1 test = new OperacionesArrayv1();

        test.TamañoArray(longitud);

        test.CargarArray();
        test.ListarContenidoArray();

        test.OrdenarArray();
        test.ListarContenidoArray();

        System.out.println("Media del array: "+test.CalcularMedia());

        test.ArrayInvertido(longitud);
    }
}
