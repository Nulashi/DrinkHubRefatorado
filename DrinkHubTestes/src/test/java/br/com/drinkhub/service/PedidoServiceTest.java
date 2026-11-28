package br.com.drinkhub.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import br.com.drinkhub.model.Pedido;
import java.time.LocalDate;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/** Valida as regras de campos obrigatorios do registro de pedidos (nao acessa o banco). */
class PedidoServiceTest {

    private final PedidoService service = new PedidoService();

    private Pedido pedidoValido() {
        return new Pedido(LocalDate.of(2026, 11, 26), "Pix", "Distribuidora Bom Gole");
    }

    private void assertErro(Pedido pedido, String mensagemEsperada) {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> service.cadastrar(pedido));
        assertEquals(mensagemEsperada, ex.getMessage());
    }

    @Test
    @DisplayName("Data do pedido nula é rejeitada")
    void dataNula() {
        Pedido p = pedidoValido();
        p.setDataPedido(null);
        assertErro(p, "Data do pedido obrigatória!");
    }

    @Test
    @DisplayName("Forma de pagamento vazia é rejeitada")
    void formaPagamentoVazia() {
        Pedido p = pedidoValido();
        p.setFormaPagamento("");
        assertErro(p, "Forma de pagamento obrigatória!");
    }

    @Test
    @DisplayName("Fornecedor vazio é rejeitado")
    void fornecedorVazio() {
        Pedido p = pedidoValido();
        p.setFornecedor("");
        assertErro(p, "Fornecedor obrigatório!");
    }

    @Test
    @DisplayName("Excluir com ID zero é rejeitado")
    void excluirIdZero() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () -> service.excluir(0));
        assertEquals("ID do pedido inválido!", ex.getMessage());
    }

    @Test
    @DisplayName("Excluir com ID negativo é rejeitado")
    void excluirIdNegativo() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () -> service.excluir(-5));
        assertEquals("ID do pedido inválido!", ex.getMessage());
    }
}
