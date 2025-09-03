package ex06;

public class Contador {

    int numero;
    int coisa;

    public Contador(int numero, int coisa) {
        this.numero = numero;
        this.coisa = coisa;

    }

    public int soma() {
        return coisa + numero;

    }

    public int menos() {
        return coisa - numero;

    }

    public int div() {
        return numero / coisa;

    }

    public int mult() {
        return coisa * numero;

    }
}
