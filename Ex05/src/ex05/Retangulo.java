package ex05;

public class Retangulo {

    int largura, altura;

    public Retangulo(int largura, int altura) {
        this.largura = largura;
        this.altura = altura;

    }

   public int area() {
    return altura * largura;
}

public int perimetro() {
    return 2 * (altura + largura);
}
}
