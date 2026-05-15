/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package statuspagamento;

public class TestePagamento {

    public static void main(String[] args) {

        PagamentoCartao pagamento = new PagamentoCartao(250.00, "1234567890123456");

        System.out.println("ANTES DO PROCESSAMENTO: ");
        pagamento.exibirStatus();
        
        pagamento.processarPagamento();
        
        
        System.out.println("DEPOIS DO PROCESSAMENTO: ");
        pagamento.exibirStatus();
    }
}