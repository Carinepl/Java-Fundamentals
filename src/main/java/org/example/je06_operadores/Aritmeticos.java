package org.example.je06_operadores;

/* public class Aritmeticos {
    public static void  main(String[] args) {
      int modulo = 20 % 3;
      System.out.println("O resultado do módulo de 20 por 3 é: " + modulo);
    }
}
*/
public class Aritmeticos {
    public static void main(String[] args) {
       String nomeCompleto = "LINDA DA PROGRAMACAO" + " - " + "JAVA";
       String concatenacao = "?";

       concatenacao = 1+1+1 + "1";
       concatenacao = 1+ "1" + 1 + 1;
       concatenacao = 1 + "1" + 1 + "1";
       concatenacao = "1" + 1 + 1 + 1;
       concatenacao = "1" + (1 + 1 + 1);
    }
}

//EXPLICAÇÃO DE CADA LINHA
// nomeCompleto = "LINDA DA PROGRAMACAO - JAVA" (concatena duas strings)
// concatenacao = "111" (1+1+1 é avaliado primeiro, resultando em 3, e depois concatenado com "1")
//obs: debugar o código para ver o resultado de cada linha
