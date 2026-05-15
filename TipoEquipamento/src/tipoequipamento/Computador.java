/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tipoequipamento;

/**
 *
 * @author Admin
 */
public class Computador extends Equipamento {
    
    private String processador;
    private String TipoEquipamento;
    
    public Computador(String nome,
            String modelo,
            TipoEquipamento tipo,
            String processador) {
        
        super(nome, modelo, tipo);
        
        this.processador = processador;
    }
    
    public String getProcessador(){
        return processador;
        
    }
    @Override
    public void exibirDados(){
        
        super.exibirDados();
        
        
      System.out.println("Nome: " + nome);
      System.out.println("Modelo: " + modelo);
      System.out.println("Tipo do Equipamento: " + TipoEquipamento);
      System.out.println("Processador: " + processador);  
    }
            
    
}
