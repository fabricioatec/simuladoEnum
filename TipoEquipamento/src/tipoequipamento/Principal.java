/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tipoequipamento;

/**
 *
 * @author Admin
 */
public class Principal {
    public static void main(String[] args) {
        
        Computador computador = new Computador(
                "Dell",
                "Inspiron",
                TipoEquipamento.COMPUTADOR,
                "Intel i5 "
        );
        
        computador.exibirDados();
    }
    
}
