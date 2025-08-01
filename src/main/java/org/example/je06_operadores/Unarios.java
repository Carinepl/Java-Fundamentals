package org.example.je06_operadores;

public class Unarios {
    public static void main(String[] args) {
        int numero = +5;
        numero = numero++;
        System.out.println(++numero);
        System.out.println(-numero);
    }
}
//OUTRO EXEMPLO DE OPERADORES UNÁRIOS
/*
package org.example.je06_operadores;
public class Unarios {
    public static void main(String[] args) {
        boolean verdadeiro = true;
        boolean falso = !(1==1);

        System.out.println(falso);
        }
    }

*/


// EXPLICAÇÃO:
// O operador unário + é usado para indicar que o número é positivo, mas não tem efeito prático.
// O operador unário ++ incrementa o valor da variável em 1.
// O operador unário -- decrementa o valor da variável em 1.
// O operador unário ! inverte o valor booleano (de true para false ou vice-versa).