package Animales;

import java.util.Random;

public class Animal {
    //atributos son las características
    private String tipo; //raza, especie
    private String nombre;
    private Fecha fechaNacimiento;
    public static String []tipos = {"Gato", "Michi", "Peludo", "Gordito"};
    public static String []nombres = {"Manchas","Bigotitos", "Garfield", "Dora"};

    //constructores
    public Animal(){
        //hacer random los tipos de los animales
        //array de tamaño 5 y que devuelva nombre aleatorio y tipo aleatorio
        Random random = new Random();
        tipo = tipos[random.nextInt(0, tipos.length)];
        nombre = nombres[random.nextInt(0,nombres.length)];
        fechaNacimiento = new Fecha();
    }

    //setter-deberes
    public void setNombre(String NuevoNombre){
        this.nombre=NuevoNombre;
    }
    public void setTipo(String NuevoTipo){this.tipo=NuevoTipo;}
//    public void setFechaNacimiento(Fecha NuevaFecha){
//        if (fechaNacimiento.getAnyo()>2020){
//            this.fechaNacimiento=NuevaFecha;
//        }
//    }

    //getter
    public String getNombre(){
        return nombre;
    }
    public String getTipo(){
        return tipo;
    }
    public Fecha getFecha(){return fechaNacimiento;}

    //toString
    public String toString(){
        //Hacer un StringBuilder - deberes
        return tipo+ " "+ nombre + " "+ fechaNacimiento;
    }
}
