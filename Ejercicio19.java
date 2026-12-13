public class Ejercicio19 {
    public static void main(String[] args) {
        Cliente cliente1 = new Cliente();
        cliente1.setNombre("Alberto");
        cliente1.setApellidoPaterno("Arenas");
        cliente1.setApellidoMaterno("Aguirre");
        cliente1.setNumeroDeCliente(1001);
        cliente1.imprimirCampos();
    }
}

class Cliente {
    private String nombre;
    private String apellidoPaterno;
    private String apellidoMaterno;
    private int numeroDeCliente;

    public Cliente() {
        nombre = "";
        apellidoPaterno = "";
        apellidoMaterno = "";
        numeroDeCliente = 0;
    }

    public String getNombre() { return nombre; }
    public void setNombre(String pNombre) { nombre = pNombre; }
    public String getApellidoPaterno() { return apellidoPaterno; }
    public void setApellidoPaterno(String pApellidoPaterno) { apellidoPaterno = pApellidoPaterno; }
    public String getApellidoMaterno() { return apellidoMaterno; }
    public void setApellidoMaterno(String pApellidoMaterno) { apellidoMaterno = pApellidoMaterno; }
    public int getNumeroDeCliente() { return numeroDeCliente; }
    public void setNumeroDeCliente(int pNumeroDeCliente) { numeroDeCliente = pNumeroDeCliente; }

    public void imprimirCampos() {
        System.out.println("Cliente:" +
                "\n\tnombre = " + nombre +
                "\n\tapellidoPaterno = " + apellidoPaterno +
                "\n\tapellidoMaterno = " + apellidoMaterno +
                "\n\tnumeroDeCliente = " + numeroDeCliente);
    }
}
