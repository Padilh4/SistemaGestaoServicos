/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistemagestaoservicos;

/**
 *
 * @author MIZAELDAROSAGIEHL
 */
public class CorteCabelo extends Servico{
  public CorteCabelo() {
        this.precoBase = 30.0;
        this.descricao = "Corte de Cabelo";
    }

    @Override
    double calcularPreco() {
       return 50.0;
    }

    

    
}
