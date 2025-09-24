/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.edu.catalogo;

/**
 *
 * @author Leandro
 */
public class Livro {
    String titulo;
    String autor;
    int anoPublicacao;
    public Livro(String titulo, String autor, int anoPublicacao){
        this.titulo = titulo;
        this.autor = autor;
        this.anoPublicacao = anoPublicacao;
    }
    public void exibirInformacoes(){
        System.out.println("------------Informacao do Livro----------");
        System.out.printf("Livro: %s%n", titulo);
        System.out.printf("Autor: %s%n", autor);
        System.out.printf("Ano da Publicacao: %d%n", anoPublicacao);
        System.out.println("------------------------------------------");

    }
}
