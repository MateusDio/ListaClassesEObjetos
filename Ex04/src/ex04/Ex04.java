
package ex04;


public class Ex04 {

    
    public static void main(String[] args) {
        Livro liv = new Livro("Dragon Ball", "Akira Toriyama", 120, 10);
        System.out.println("Titulo: " + liv.titulo);
        System.out.println("Autor: " + liv.autor);
        System.out.println("Número de página: " + liv.numPag);
        System.out.println("Número de exemplares: " + liv.numLiv);
        liv.emprestarLivr(true);
        liv.devolverLivr(false);
    }
    
}
