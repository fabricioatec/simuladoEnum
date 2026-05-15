/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package statuspagamento;
public class PagamentoCartao extends Pagamento {

    private String numeroCartao;

    public PagamentoCartao(double valor, String numeroCartao) {
        super(valor);
        this.numeroCartao = numeroCartao;
    }

    @Override
    public void processarPagamento() {

        status = StatusPagamento.PROCESSANDO;

        String ultimosDigitos = numeroCartao.substring(numeroCartao.length() - 4);

        System.out.println("Processando pagamento...");
        System.out.println("Cartão final: " + ultimosDigitos);
        System.out.println("Valor: R$ " + valor);

        status = StatusPagamento.CONCLUIDO;

        System.out.println("Pagamento concluído!");
    }

}
