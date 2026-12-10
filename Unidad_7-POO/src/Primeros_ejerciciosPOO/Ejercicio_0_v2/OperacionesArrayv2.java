package Primeros_ejerciciosPOO.Ejercicio_0_v2;

import java.util.Random;

public class OperacionesArrayv2 {

    public static int[] CrearArray(int longitud){
        int [] array = new int[longitud];
        return array;
    }

    public static void CargarArray(int [] array){
        Random random = new Random();
        for (int x = 0; x < array.length; x++) {
            array[x]= random.nextInt(0, 101);
        }
    }

    public static void ListarArray(int [] array){
        for (int x = 0; x < array.length; x++) {
            System.out.print(array[x]+" ");
        }
        System.out.println();
    }

    public static void OrdenarArray(int [] array){
        int caja;
        for (int x = 1; x < array.length; x++) {
            if (array[x-1]>array[x]){
                caja=array[x-1];
                array[x-1]=array[x];
                array[x]=caja;
                x=0;
            }
        }
    }

    public static float MediaArray(int [] array, int longitud){
        int media=0;
        for (int x = 0; x < array.length; x++) {
            media=media+array[x];
        }
        return media/longitud;
    }

    public static void InvertidoArray(int [] array, int longitud){
        for (int x = longitud-1; x >= 0; x--) {
            System.out.print(array[x]+" ");
        }
    }
}
