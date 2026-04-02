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
    
    if (tipo.equalsIgnoreCase("C")) {
        System.out.println("Calculando preço para Cabelo...");
        
        CorteCabelo cabelo = new CorteCabelo();
        cabelo.cliente = cliente;
        cabelo.descricao = descricao;
        
        lista.add(cabelo); 
        return cabelo;
    } else if (tipo.equalsIgnoreCase("B")) {
        System.out.println("Calculando preço para Barba...");
        
        CorteBarba barba = new CorteBarba();
        barba.cliente = cliente;
        barba.descricao = descricao;
return barba;
        
    } else {
        System.out.println("Erro: Esse servico nao existe. Digite C ou B.");
    }
    
     return null;
}
    
    
    
    public void listarServicos(ArrayList<Servico> lista) {
        
        System.out.println("--- LISTA DE SERVIÇOS ---");
        for (Servico s : lista) {
            
            System.out.println("Cliente: " + s.cliente + " | Descrição: " + s.descricao);
        }
    }
    
    
    
    
}
