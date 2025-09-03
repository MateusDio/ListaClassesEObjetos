package ex04;

public class Livro {

    String titulo, autor;
    int numPag, numLiv;

    public Livro(String titulo, String autor, int numPag, int numLiv) {
        this.autor = autor;
        this.numLiv = numLiv;
        this.numPag = numPag;
        this.titulo = titulo;

    }

    public void emprestarLivr(boolean emp) {
        if (emp == true) {
            numLiv--;
            System.out.println("Você está emprestando o livro! A quantidade de livro é: " + numLiv);
            

        } else {
            System.out.println("Nenhum livro emprestado no momento!");

        }

    }

    public void devolverLivr(boolean dev) {
        if (dev == true) {
            numLiv++;
            System.out.println("O livro foi devolvido!A quantidade de livro é: " + numLiv);
            

        }else{
        
            System.out.println("O livro não foi devolvido!");
        
        
        }

    }
}
