public class Ejercicio16 {
    public static void main(String[] args) {
        int variable1 = 50;
        System.out.println("Variable (antes):" + variable1);
        Acciones.imprimeIncremento(variable1);
        System.out.println("Variable (después): " + variable1);
    }
}

class Acciones {
    public static void imprimeIncremento(int valor) {
        valor = valor + 10;
        System.out.println("Valor: " + valor);
    }
}
