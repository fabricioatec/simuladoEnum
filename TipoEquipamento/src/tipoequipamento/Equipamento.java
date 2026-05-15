/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tipoequipamento;

/**
 *
 * @author Admin
 */
public class Equipamento {
    String nome;
    String modelo;
    private TipoEquipamento tipo;
    
    public Equipamento (String nome, String modeo, TipoEquipamento tipo){
        this.nome  =  nome;
        this.modelo =  modelo;
        this.tipo = tipo;
    }
    
    public String getNome(){
        return nome;
    }
    
    public String getModelo(){
        return modelo;
    }
    
    public TipoEquipamento getTpo(){
        return tipo;
        
    }
    
    public void exbirDados(){
      
        
        System.out.println("Nome: " + nome);
        System.out.println("Modelo: " + modelo);
        System.out.println("Tipo: " + tipo); 
    }

    void exibirDados() {
    }
    
    
    
           
    
}
