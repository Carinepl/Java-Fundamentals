package org.example.je06_operadores;

public class Ternario {
    public static void main(String[] args) {
        String nome = "Carine";
        int idade = 32;
        final int MAIOR_IDADE = 18;
        boolean maiorDeIdade = idade >= MAIOR_IDADE;
        String mensagem = "Olá, " + nome + "! Você tem " + idade + " anos. " +
                (maiorDeIdade ? "Você é maior de idade." : "Você é menor de idade.");
        System.out.println(mensagem);
    }
}
