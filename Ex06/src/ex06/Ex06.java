package ex06;

public class Ex06 {

    public static void main(String[] args) {
        Contador cont = new Contador(5, 10);
        System.out.println("Soma: " + cont.soma());
        System.out.println("Subtração: " + cont.menos());
        System.out.println("Multiplicação: " + cont.mult());
        System.out.println("Divisão: " + cont.div());
    }

}
