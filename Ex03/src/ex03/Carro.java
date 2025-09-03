package ex03;

public class Carro {

    String marca, modelo;
    int ano, velocidade;

    public Carro(String marca, String modelo, int ano, int velocidade) {
        this.marca = marca;
        this.modelo = modelo;
        this.ano = ano;
        this.velocidade = velocidade;
    }

    public void acelerar(boolean ace) {
        if (ace == true) {
            System.out.println("O carro está acelerando!");

        } else {
            System.out.println("O carro está parado!");

        }
    }

    public void desacelerar(boolean des) {
        if (des == false) {
            System.out.println("Está desacelerando");
        }else{
            System.out.println("Não está desacelerando!");
        }

    }
}
