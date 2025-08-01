package org.example.je06_operadores;

public class Relacionais {
    public static  void  main(String[] args) {
        int numero1 = 10;
        int numero2 = 2;

        if(numero1 > numero2) {
            System.out.println("Numero1 é maior que numero 2");
}
        if(numero1 < numero2) {
            System.out.println("Numero1 é menor que numero2");
        }
        if(numero1 >= numero2) {
            System.out.println("Numero1 é maior ou igual a numero2");
        }
        if(numero1 <= numero2) {
            System.out.println("Numero1 é menor ou igual a numero2");
        }
        if(numero1 == numero2) {
            System.out.println("Numero1 é igual a numero2");
        }
        if(numero1 != numero2) {
            System.out.println("Numero1 é diferente de numero2");
        }
    }
}

// Explicação:
// == (igualdade) - Verifica se dois valores são iguais.
// != (diferença) - Verifica se dois valores são diferentes.
// > (maior que) - Verifica se o valor à esquerda é maior que o valor à direita.
// < (menor que) - Verifica se o valor à esquerda é menor que o valor à direita.
// >= (maior ou igual a) - Verifica se o valor à esquerda é maior ou igual ao valor à direita.
