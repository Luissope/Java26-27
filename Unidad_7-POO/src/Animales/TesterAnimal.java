package Animales;

import Animales.Animal;

public class TesterAnimal {
    public static void main(String[] args) {
        Animal animal = new Animal();
        System.out.println(animal.getFecha());
        System.out.println(animal);

        animal.setNombre("Manuel");
        System.out.println(animal.getNombre());
        animal.setTipo("Avión");
        System.out.println(animal.getTipo());

        //-deberes Generar animales random (hecho)

    }
}
