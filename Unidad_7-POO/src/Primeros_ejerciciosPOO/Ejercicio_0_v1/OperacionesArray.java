package Primeros_ejerciciosPOO.Ejercicio_0_v1;

import java.util.Random;

public class OperacionesArray {

//    public static int[] CrearArray(int longitud){
//        return new int[longitud];
//    }

    private int [] array; // Esto es un atributo

    public void TamañoArray(int longitud){
        array = new int[longitud];
    }

    public void CargarArray(){
        Random random = new Random();
        for (int x = 0; x < array.length; x++) {
            array[x]= random.nextInt(0,101);
        }
        System.out.print("Array cargado: ");
    }

    public void ListarContenidoArray(){
        for (int l = 0; l < array.length; l++) {
            System.out.printf(array[l]+" ");
        }
        System.out.println();
    }

    public void OrdenarArray(){
        int ordenador;
        for (int x = 1; x < array.length; x++) {
            if (array[x-1]>array[x]){
                ordenador=array[x-1];
                array[x-1]=array[x];
                array[x]=ordenador;
                x=0;
            }
        }
        System.out.print("Array ordenado: ");
    }

    public float CalcularMedia(){
        int media=0;
        for (int x = 0; x < array.length; x++) {
            media=media+array[x];
        }
        return (float) media /array.length;
    }

    public void ArrayInvertido(int longitud){
        System.out.print("Array invertido: ");
        for (int x = longitud-1; x >= 0; x--) {
            System.out.print(array[x]+" ");
        }
    }

}
