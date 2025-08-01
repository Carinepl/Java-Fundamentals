package org.example;
public class Main {
    public static void main(String[] args) {
        String hello = "Hello, World!";
    String mensagem = (hello != null && !hello.isEmpty())
        ? "A mensagem é: " + hello
        : "A mensagem está vazia ou nula.";
      System.out.println(mensagem);}
    }