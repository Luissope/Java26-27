package Primeros_ejerciciosPOO.Ejercicio_0_v2;

import Primeros_ejerciciosPOO.Ejercicio_0_v1.OperacionesArrayv1;

import java.util.Scanner;

public class Tester {
    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);
        System.out.print("Dime la longitud del array: ");
        int longitud = leer.nextInt();

        int [] array = OperacionesArrayv2.CrearArray(longitud);

        OperacionesArrayv2.CargarArray(array);
        OperacionesArrayv2.ListarArray(array);

        OperacionesArrayv2.OrdenarArray(array);
        OperacionesArrayv2.ListarArray(array);

        System.out.println(OperacionesArrayv2.MediaArray(array, longitud));

        OperacionesArrayv2.InvertidoArray(array, longitud);
    }
}
