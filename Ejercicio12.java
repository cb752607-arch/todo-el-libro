public class Ejercicio12 {
    public static void main(String[] args) {
        Rectangulo rectangulo1 = new Rectangulo();
        Rectangulo rectangulo2 = new Rectangulo(7, 11);
        Rectangulo rectangulo3 = new Rectangulo(13, 17);
        rectangulo1.imprimirCampos();
        rectangulo2.imprimirCampos();
        rectangulo3.imprimirCampos();
    }
}

class Rectangulo {
    private int base;
    private int altura;

    public Rectangulo() {
        base = 1;
        altura = 1;
    }

    public Rectangulo(int pBase, int pAltura) {
        base = pBase;
        altura = pAltura;
    }

    public void imprimirCampos() {
        System.out.println("Base: " + base);
        System.out.println("Altura: " + altura);
        System.out.println();
    }
}
