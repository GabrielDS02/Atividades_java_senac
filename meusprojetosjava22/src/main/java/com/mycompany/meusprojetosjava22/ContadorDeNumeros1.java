package com.mycompany.meusprojetosjava22;

import java.util.Scanner;

public class ContadorDeNumeros1{
    public static void main(String[] args) {
        Scanner con = new Scanner(System.in);

        boolean tentarNovamente = true;

        // Loop que permite repetir o processo, caso o usuário queira tentar novamente
        while (tentarNovamente) {
            System.out.print("Usuário, por favor digite seu nome para maiores informações: ");
            String nome1 = con.nextLine();

            System.out.printf("Colaborador %s, em primeira instância, precisamos saber um pouco dos seus dados, para fazer login: ", nome1);
            System.out.println("");

            System.out.print("Digite para mim seu CPF: ");
            String CPF = con.nextLine();
            System.out.print("Digite para mim sua matrícula: ");
            String matricula = con.nextLine();

            System.out.printf("\n============ Olá senhor %s, ao contador de metas diárias da nossa companhia da Trybe Solutions ================", nome1);
            System.out.println("");

            System.out.printf("Senhor %s, vamos registrar suas tarefas agora!\n", nome1);
            System.out.println("");

            int totalTarefas = 0; // Variável para somar todas as tarefas completadas

            // Loop para registrar tarefas
            for (int meta = 0; meta < 100; meta++) {
                // Solicitando a quantidade de tarefas completadas
                System.out.printf("Senhor %s, digite a sua quantidade de tarefas completadas (ao digitar 0, o programa finalizará): ", nome1);
                int tarefas = con.nextInt();

                // Verificando se o usuário digitou 0
                if (tarefas == 0) {
                    System.out.println("Você escolheu finalizar o programa. Obrigado por usar o sistema!");
                    break; // Interrompe o loop quando o usuário digita 0
                }

                // Somando as tarefas completadas
                totalTarefas += tarefas;

                // Caso contrário, você pode armazenar as tarefas ou exibir algo
                System.out.printf("Você completou %d tarefas nesta rodada.\n", tarefas);

                // Limpando o buffer do Scanner para evitar problemas com o nextLine()
                con.nextLine();
            }

            // Exibindo o total de tarefas completadas
            System.out.printf("Total de tarefas completadas nesta semana: %d\n", totalTarefas);

            // Perguntando ao usuário se ele quer tentar novamente
            System.out.print("Deseja tentar novamente? (sim/não): ");
            String resposta = con.nextLine().toLowerCase();

            if (resposta.equals("não") || resposta.equals("nao")) {
                tentarNovamente = false; // Finaliza o loop principal
                System.out.println("Obrigado por usar o sistema!");
            }
        }

        con.close(); // Fechando o scanner
    }
}
