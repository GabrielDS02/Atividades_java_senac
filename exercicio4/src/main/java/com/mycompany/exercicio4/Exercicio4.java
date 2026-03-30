
package com.mycompany.exercicio4;
import java.util.Scanner;

public class Exercicio4 
{

    public static void main(String[] args) 
    {
        Scanner sc = new Scanner (System.in);
        System.out.println("insira o primeiro valor, para o valor de (A): ");
        double A = sc.nextDouble();
        System.out.println("insira o segundo valor, para o valor de (B): ");
        double B = sc.nextDouble();
        
        // inversão de valores 
        {
            double inversoA = A;
            double inversob = B;
            B = inversoA;
            A = inversob;
        }
        
           System.out.printf("novo valor de A:  %.2f.%n ", A);
           System.out.printf("novo valor de B:  %.2f: ", B);
    }
}
