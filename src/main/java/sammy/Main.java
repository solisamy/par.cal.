package sammy;

public class Main {
    public static void main(String[] args) {
        Calculadora calc = new Calculadora();

        System.out.println("2 + 3 = " + calc.sumar(2, 3));
        System.out.println("3 - 2 = " + calc.restar(3, 2));
        System.out.println("2 * 3 = " + calc.multiplicar(2, 3));
        System.out.println("6 / 3 = " + calc.dividir(6, 3));
    }
}
