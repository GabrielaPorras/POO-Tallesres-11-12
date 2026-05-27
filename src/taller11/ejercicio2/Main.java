package taller11.ejercicio2;

public class Main {
    public static void main(String[] args) {
        Empleado gerente = new Gerente("Carlos", 3000000, 500000);
        Empleado vendedor = new Vendedor("Ana", 1500000, 300000);

        gerente.mostrarDetalles();
        System.out.println("-----------------");
        vendedor.mostrarDetalles();
    }
}
