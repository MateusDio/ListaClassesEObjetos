package ex05;

public class Ex05 {

    public static void main(String[] args) {
        Retangulo reta = new Retangulo(10, 20);
        System.out.println("Altura: " + reta.altura);
        System.out.println("Largura: " + reta.largura);
        System.out.println("Área: " + reta.area() );
        System.out.println("Perímetro: " + reta.perimetro());
        reta.perimetro();
    }

}
