/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistemagestaoservicos;

/**
 *
 * @author MIZAELDAROSAGIEHL
 */
public class CorteBarba extends Servico{
  public CorteBarba() {
        this.precoBase = 20.0;
        this.descricao = "Corte de Barba";
    }

    @Override
    double calcularPreco() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

}