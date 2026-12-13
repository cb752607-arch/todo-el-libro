public class Ejercicio18 {
    public static void main(String[] args) {
        Persona persona1 = new Persona();
        persona1.setNombre("Alberto");
        persona1.setApellidoPaterno("Arenas");
        persona1.setApellidoMaterno("Aguirre");
        persona1.imprimirCampos();
    }
}

class Persona {
    private String nombre;
    private String apellidoPaterno;
    private String apellidoMaterno;

    public Persona() {
        nombre = "";
        apellidoPaterno = "";
        apellidoMaterno = "";
    }

    public String getNombre() { return nombre; }
    public void setNombre(String pNombre) { nombre = pNombre; }
    public String getApellidoPaterno() { return apellidoPaterno; }
    public void setApellidoPaterno(String pApellidoPaterno) { apellidoPaterno = pApellidoPaterno; }
    public String getApellidoMaterno() { return apellidoMaterno; }
    public void setApellidoMaterno(String pApellidoMaterno) { apellidoMaterno = pApellidoMaterno; }

    public void imprimirCampos() {
        System.out.println("Persona:" +
                "\n\tnombre = " + nombre +
                "\n\tapellidoPaterno = " + apellidoPaterno +
                "\n\tapellidoMaterno = " + apellidoMaterno);
    }
}
