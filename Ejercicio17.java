public class Ejercicio17 {
    public static void main(String[] args) {
        Persona objeto1 = new Persona();
        objeto1.edad = 15;
        System.out.println("Edad (antes):" + objeto1.edad);
        Acciones.imprimeCambioDeEdad(objeto1);
        System.out.println("Edad (después): " + objeto1.edad);
    }
}

class Acciones {
    public static void imprimeCambioDeEdad(Persona persona) {
        persona.edad = persona.edad + 10;
        System.out.println("Edad: " + persona.edad);
    }
}

class Persona {
    public int edad;
}
