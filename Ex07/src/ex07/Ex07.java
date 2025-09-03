
package ex07;


public class Ex07 {

    
    public static void main(String[] args) {
        Estudante estu = new Estudante("Mateus", 12, "matemática");
        estu.adcMat("asdasdasdas");
        
        System.out.println("Nome: " + estu.nome);
        System.out.println("Idade: " + estu.idade);
        estu.listarDisciplinas();
    }
    
}
