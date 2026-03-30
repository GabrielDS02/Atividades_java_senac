package com.mycompany.exercio2;
import java.util.Scanner;

public class Exercio2 
{

    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("digite seu nome vendedor! : ");
        String nome = sc.nextLine();
        
        System.out.println("digite o numero de seu salario fixo! : ");
        double salarioFixo = sc.nextDouble();
        
        System.out.println ("digite o valor de seu total de vendas efetuadas no mes, (dinheiro): ");
        double vendasTotais = sc.nextDouble();
        
        
        double comissao = (vendasTotais * 0.15);
        double salarioFinal = (salarioFixo + comissao);
        
        System.out.printf("nome: %s.%n", nome);
        System.out.printf("salario fixo: %.2f.%n", salarioFixo);
        System.out.printf("slario ja com a comissão: %.2f.%n", salarioFinal);
        
    }
}
