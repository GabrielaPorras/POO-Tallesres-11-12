package taller12.ejercicio1;

public class Persona implements Hablador, Trabajador {
    @Override
    public void hablar() {
        System.out.println("La persona esta hablando durante la reunion.");
    }

    @Override
    public void trabajar() {
        System.out.println("La persona esta trabajando en su proyecto.");
    }
}
