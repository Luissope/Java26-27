package Alumnos;

import java.util.Arrays;

public class Tester {
    public static void main(String[] args) {
        Alumno alumno = new Alumno();
        Alumno alumno1 = new Alumno("Juan", "Tobos", "112341234x");

        System.out.println(alumno);
        System.out.println(alumno1);

        alumno1.setNombre("Juana");
        System.out.println(alumno1);

        Alumno personalizado = new Alumno("Gema","Garcia", "234123412x");
        System.out.println(personalizado);

        Alumnos miClase = new Alumnos();
        Alumno [] lista = miClase.getDam1();

        System.out.println(Arrays.toString(lista));

        System.out.println(miClase);

        miClase.agregarAlumno(personalizado);

        Alumno nada = new Alumno("", "","");
        System.out.println(nada); // Para saber que alumno ha sido el que se ha dado de baja
        miClase.darBajaAlumnoRandom(nada);
        System.out.println(miClase);


        Alumno nuevo = new Alumno("Alejandro", "Cogolludo", "987654321M");
        miClase.agregarAlumno(nuevo);
        System.out.println(miClase);

    }
}
