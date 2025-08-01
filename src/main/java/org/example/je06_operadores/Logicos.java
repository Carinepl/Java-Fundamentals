package org.example.je06_operadores;

public class Logicos {
    public static void main(String[] args) {
        boolean condicao1 = true;
        boolean condicao2 = false;

        if (condicao1 && condicao2)
            System.out.println("Os dois valores precisam ser verdadeiros.");
        if (condicao1 || condicao2)
                System.out.println("Um dos valores precisa ser verdadeiro.");
        }
    }



// && (AND) - Retorna verdadeiro se ambos os operandos forem verdadeiros.
// || (OR) - Retorna verdadeiro se pelo menos um dos operandos for verdadeiro.