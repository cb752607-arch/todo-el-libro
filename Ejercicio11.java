public class Ejercicio11 {
    public static void main(String[] args) {
        Persona persona = new Persona("Alex", 20);
        persona.imprimirCampos();
        persona.setNombre("Beto");
        persona.setEdad(19);
        persona.imprimirCampos();
    }
}

class Persona {
    private String nombre;
    private int edad;

    public Persona(String pNombre, int pEdad) {
        nombre = pNombre;
        edad = pEdad;
    }

    public void imprimirCampos() {
        System.out.println("Nombre: " + nombre);
        System.out.println("Edad: " + edad);
        System.out.println();
    }

    public void setNombre(String valor) { nombre = valor; }
    public void setEdad(int valor) { edad = valor; }
}
