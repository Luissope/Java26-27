package Alumnos;

import java.util.Arrays;
import java.util.Random;

public class Alumnos {
    // atributo array de alumnos
    private Alumno[] dam1;
    private String aula;

    public Alumnos(){
        dam1 = new Alumno[30];
        for (int i = 0; i < dam1.length; i++) {
            dam1[i] = new Alumno();
        }
        aula= "B004";
    }

    /**
     *
     * @return
     */
    public Alumno[] getDam1(){
        return dam1;
    }

    /**
     * Buscar un hueco en el array e introducir al alumno
     * @param nuevo es el nuevo Alumno que debe ser agregado al array
     * @return true si hay hueco y han metido
     */
    public boolean agregarAlumno(Alumno nuevo){
        for (int x = 0; x < dam1.length; x++) {
            if (dam1[x].getNombre().isEmpty() && dam1[x].getApellidos().isEmpty() && dam1[x].getNif().isEmpty()){
                System.out.println("Esta vacio "+x);
                dam1[x]=nuevo;
            } else {
                System.out.println("No hay hueco");
            }

        }
        return true;
    }

    /**
     * Quita a un alumno random del array
     * @return
     */
    public boolean darBajaAlumnoRandom(Alumno nada){
        Random random = new Random();
        int baja = random.nextInt(0, dam1.length);
        System.out.println(baja);
        this.dam1[baja]=nada;
        return true;
    }


    @Override
    public String toString() {
        return Arrays.toString(dam1);
    }
}
