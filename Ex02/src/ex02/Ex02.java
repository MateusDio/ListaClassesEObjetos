
package ex02;


public class Ex02 {

   
    public static void main(String[] args) {
            
        ContaBancaria conta = new ContaBancaria("Maria", 12345, 1000);

       
        conta.depositar(500);   
        conta.sacar(200);       
        conta.sacar(2000);      

        
        System.out.println("Saldo final: R$ " + conta.getSaldo());
        
    }
    
}
