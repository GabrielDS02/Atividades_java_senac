
package com.mycompany.meusprojetosjava22;
import java.util.Scanner;
public class contadorDeNumeros
{
    public static void main(String[] args)
    {
        Scanner con = new Scanner(System.in);
     
            
            boolean tentarNovamente = true;
            
            while(tentarNovamente)
            {
                System.out.print("usuário por favor digite seu nome para maiores informações: ");
                String nome1 = con.nextLine();
                

                System.out.printf("Colaborador %s, em primeira instancia, precisamos saber um pouco dos seus dados, para fazer login: ", nome1);
                System.out.println("");
                
                System.out.print("digite para mim seu CPF: ");
                String CPF = con.nextLine();
                System.out.print("digite para mim sua matricula: ");
                String matricula = con.nextLine();
                
                System.out.printf("\n============olá senhor %s, ao contador de metas diárias da nossa companhia da trybe solutions==================", nome1);
                System.out.println("");
                
                System.out.printf("senhor %s, vamos registras suas tarefas agora !\n", nome1);
                System.out.println("");
                
                int totalTarefas = 0;
                
                for (int meta = 0; meta < 100; meta++)
                {
                    System.out.printf("Senhor %s, digite a sua quantidade de tarefas completadas (ao digitar 0 tarefas o programa fanalizará)",nome1 + meta);
                    int tarefas = con.nextInt();
                    
                        if (tarefas == 0)
                        {
                            System.out.printf("%s, muito obrigado por usar nosso programa da trybe solutions \n",nome1);
                            System.out.println("");
                            break;
                        }
                            System.out.printf("%s, você conseguiu relizar %d tarefas. \n",nome1, tarefas );
                            System.out.println("");
                            
                                if 
                            
                            
                  }
                }
                con.close();
              }          
            }
            
   
