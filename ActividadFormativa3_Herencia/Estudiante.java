public class Estudiante extends Persona {

    // Atributo propio del estudiante
    private String matricula;

    // Constructor
    public Estudiante(String nombre, int edad, String matricula) {
        super(nombre, edad); // Llama al constructor de Persona
        this.matricula = matricula;
    }

    // Sobrescribe el método de la clase Persona
    @Override
    public void mostrarDatos() {
        super.mostrarDatos(); // Muestra nombre y edad
        System.out.println("Matrícula: " + matricula);
        System.out.println("--------------------");
    }

    // Método propio de Estudiante
    public boolean esMayorDeEdad() {
        return edad >= 18;
    }
}
 