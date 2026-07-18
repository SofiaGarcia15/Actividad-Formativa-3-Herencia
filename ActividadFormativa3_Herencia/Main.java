public class Main {

    public static void main(String[] args) {

        Estudiante estudiante = new Estudiante("Juan Pérez", 20, "A12345");

        estudiante.mostrarDatos();

        if (estudiante.esMayorDeEdad()) {
            System.out.println("El estudiante es mayor de edad.");
        } else {
            System.out.println("El estudiante es menor de edad.");
        }
    }
}