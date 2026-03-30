
package com.mycompany.exercicio1;
import java.util.Scanner;

public class Exercicio1 
{

    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("---------------------------------------------------------------------------------------------------------------");
        System.out.println("digite oque se pede para voce ter o consumo médio de seu altomovel !");
        System.out.println("---------------------------------------------------------------------------------------------------------------");
        
        System.out.println("digite a sua distancia total percorrida: ");
        double distancia = sc.nextDouble();
        
        System.out.println("digite o total de combustivel gasto: ");
        double combustivel = sc.nextDouble();
        
        
        double ConsumoMedio = (distancia / combustivel);
        
        System.out.printf ("Com a sua distancia total percorrida que seria: %.2f.%n  Combustivel tambem total gasto que seria: %.2f.%n temos a conta do seu Consumo médio que seria: %.2f. ", distancia, combustivel, ConsumoMedio);
        
         
        sc.close();
    }
}
