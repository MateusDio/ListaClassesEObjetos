
package ex03;


public class Ex03 {

   
    public static void main(String[] args) {
        Carro car = new Carro("Sedan", "Preto", 2008, 50);
        car.acelerar(true);
        car.desacelerar(true);
        System.out.println("Informações do carro:");
        System.out.println("Marca: " + car.marca);
        System.out.println("Modelo: " + car.modelo);
        System.out.println("Ano: " + car.ano);
        System.out.println("Velocidade: " + car.velocidade);
        
    }
    
}
