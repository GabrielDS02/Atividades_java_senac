
package com.mycompany.exercicio3;
import java.util.Scanner;
public class Exercicio3
{

    public static void main(String[] args)
    {
        Scanner sc = new Scanner (System.in);
        
        System.out.println("digite seu nome aluno: ");
        String nome = sc.nextLine();
        
        System.out.println("digite a nota da sua primeira prova: ");
        double n1 = sc.nextDouble();
  
        System.out.println("digite a nota da  sua segunda prova : ");
        double n2 = sc.nextDouble();
   
        System.out.println("digite a nota da sua terceira prova: ");
        double n3 = sc.nextDouble();
        
        
        double media = ((n1 + n2 + n3) / 3);
        
        System.out.printf("o seu nome informado foi: %s.%n", nome);
        System.out.printf("a sua media das suas notas seria: %.2f%n ", media);

       if (media < 15)
        {
            System.out.printf("%s com a sua media de suas tres provas sendo: %.2f, voce infelizmente foi reprovado", nome, media);
        }
       else 
       {
           System.out.printf("%s com a sua media de suas tres provas sendo: %.2f, voce foi aprovado com exito, parabens formando", nome, media);
       }
      
       sc.close();
    }
}

