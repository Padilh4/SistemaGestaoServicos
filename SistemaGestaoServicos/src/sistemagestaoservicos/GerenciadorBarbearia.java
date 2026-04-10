/*

 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license

 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template

 */

package sistemagestaoservicos;



import java.util.ArrayList;



/**

 *

 * @author MIZAELDAROSAGIEHL

 */

public class GerenciadorBarbearia {

    

 public Servico RegistrarServico(String cliente, String descricao, String tipo, ArrayList<Servico> lista) {
Servico novoServico = null;
    if (tipo.equalsIgnoreCase("C")) {

        

        novoServico = new CorteCabelo();
        

    } else if (tipo.equalsIgnoreCase("B")) {


        novoServico = new CorteBarba();
        

    } else if (tipo.equalsIgnoreCase("CB")){

        System.out.println("Calculando preço para Cabelo e Barba...");

       
        novoServico = new CorteCabelo();
        CorteBarba barba = new CorteBarba();
        novoServico.precoBase += barba.precoBase;
        novoServico.descricao = descricao;

        

    }
   if (novoServico != null) {
            novoServico.cliente = cliente; 
            if (descricao != null && !descricao.isEmpty()) {
                novoServico.descricao += " - OBS: " + descricao;
            }
          
            return novoServico;
        }
        return null;
    }

    

    

    
public void listarServicos(ArrayList<Servico> lista) {
        System.out.println("\n--- LISTA DE AGENDAMENTOS ---");
        for (Servico s : lista) {
            System.out.println("Cliente: " + s.cliente + " | " + s.descricao + " | Valor: R$" + s.precoBase);
        }
    }
}