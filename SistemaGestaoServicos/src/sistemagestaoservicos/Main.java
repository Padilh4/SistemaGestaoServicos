/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package sistemagestaoservicos;

import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author ARTHURCARDOSOPADILHA
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        
Scanner teclado = new Scanner(System.in);
ArrayList<Servico> lista = new ArrayList<>();
        int opcao = 0;
        int opcao2 = 0;
        GerenciadorBarbearia GB = new GerenciadorBarbearia();
        do{
            System.out.println(" === MENU BARBEIRO ===");
            System.out.println("1- AGENDAR CORTE");
            System.out.println("2- VERIFICAR AGENDAMENTOS");
            System.out.println("3- RENDIMENTO GERAL");
            System.out.println("Selecione uma opcao");
            opcao = teclado.nextInt();
            teclado.nextLine();
            
            switch(opcao){
                case 1:

    do {
        System.out.println(" === MENU CORTES === ");
        System.out.println("1- Corte de Cabelo");
        System.out.println("2- Corte de Barba");
        System.out.println("3- Cabelo e Barba");
        System.out.println("0- Sair");
        
        opcao2 = teclado.nextInt(); // Lê o número
        teclado.nextLine(); // <-- LIMPEZA OBRIGATÓRIA AQUI

        if (opcao2 != 0) {
            System.out.println("Nome do cliente?");
            String nomeNovo = teclado.nextLine(); // Agora ele vai parar e esperar você digitar!
            
            System.out.println("Qual detalhe gostaria de acrescentar?");
            String descricaoNovo = teclado.nextLine();

            String tipo = "";
            if (opcao2 == 1) tipo = "C";
            else if (opcao2 == 2) tipo = "B";
            else if (opcao2 == 3) tipo = "CB";

            // Envia para o gerenciador cadastrar
            lista.add(GB.RegistrarServico(nomeNovo, descricaoNovo, tipo, lista));
            
            // Força a saída do menu de cortes após cadastrar (opcional)
            opcao2 = 0; 
        }
    } while (opcao2 != 0);
    break;
                                

                case 2:
                    System.out.println("LISTA DE AGENDAMENTOS");
                    for(Servico s : lista){
                        System.out.println("Nome: " + s.cliente + "\nPreco: R$" + s.precoBase + "\nDescricao do corte: " +s.descricao );
                    }
                    
                    
                    break;
                    
                    
                    
                case 3:
                    Double ValorFaturamento = 0.0;
                    for(Servico s : lista){
                        ValorFaturamento += s.precoBase;
                    }
                    
                    System.out.println("VALOR TOTAL FATURAMENTO: " + ValorFaturamento);
                    break;
                    
                case 0:
                    
                    break;
                    
                    
                default:
                    
                    
                    
            }
        }while(opcao != 0);
        
        
        
        
        
        
    }
    
}
