
package ex01;


public class Pessoa {
    
    String nome;
    int idade;
    String profissao;

   
    Pessoa(String nome, int idade, String profissao) {
        this.nome = nome;
        this.idade = idade;
        this.profissao = profissao;
    }

  
    void exibirDetalhes() {
        System.out.println("Nome: " + nome);
        System.out.println("Idade: " + idade + " anos");
        System.out.println("Profissão: " + profissao);
    }
}

