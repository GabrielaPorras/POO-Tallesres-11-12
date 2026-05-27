package taller12.ejercicio2;

public class Animal implements Volador, Nadador {
    @Override
    public void volar() {
        System.out.println("El animal esta volando por el cielo.");
    }

    @Override
    public void nadar() {
        System.out.println("El animal esta nadando en el rio.");
    }
}
