package ex07;

import java.util.ArrayList;
import java.util.List;

public class Estudante {

    String nome,nome2;
    int idade;
    List<String> materias = new ArrayList<>();
    
    public Estudante(String nome, int idade, String nome2){
    this.nome = nome;
    this.idade = idade;
    this.materias.add(nome2);
    
    
    }
    
    public void adcMat(String mater){
    materias.add(mater);
    
    
    }
    
    
      public void listarDisciplinas() {
        System.out.println("Disciplinas de " + nome + ":");
        for (String d : materias) {
            System.out.println("- " + d);
        }
    }
    
    
  
    
    
    
    
    
    
    
    
    

}
