/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package br.edu.catalogo;

/**
 *
 * @author Leandro
 */
public class BrEduCatalogo {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Livro[] livro = new Livro[5];
        livro[0] = new Livro("Alice no pais das maravilhas", "Lewis Carroll", 2002);
        livro[1] = new Livro("Harry poter", "J.K.ROWLING", 1997);
        livro[2] = new Livro("JAVA Como Programar", "Paul. J. Deitel", 1996);
        livro[3] = new Livro("Livro POO Java", "Jesimar da Silva Arantes", 2020);
        livro[4] = new Livro("JAVA para Leigos", "Barry A. Burd", 2006);
       
        for (int i =0; i < livro.length; i++){
            if(livro[i].titulo.contains("JAVA")){
                livro[i].exibirInformacoes();
            }
        }
   

       
    }
    
}
