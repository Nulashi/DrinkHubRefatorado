package br.com.drinkhub.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import br.com.drinkhub.model.Bebida;
import java.math.BigDecimal;
import java.sql.Date;
import java.time.LocalDate;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class BebidaRegrasTest {

    // Data fixa para o teste nao depender do dia em que for executado
    private static final LocalDate HOJE = LocalDate.of(2026, 11, 26);

    private static BigDecimal bd(String valor) {
        return new BigDecimal(valor);
    }

    private static Bebida bebida(String compra, String venda, LocalDate validade, int estoque) {
        Bebida b = new Bebida();
        b.setNome("Cerveja Pilsen");
        b.setMarca("Marca X");
        b.setTipo("Cerveja");
        b.setPrecoCompra(compra == null ? null : bd(compra));
        b.setPrecoVenda(venda == null ? null : bd(venda));
        b.setValidade(validade == null ? null : Date.valueOf(validade));
        b.setQuantidadeEstoque(estoque);
        return b;
    }

    // ---------- Margem de lucro ----------

    @Test
    @DisplayName("Margem: compra R$ 5,00 e venda R$ 8,00 resulta em 60%")
    void margemDeSessentaPorCento() {
        assertEquals(bd("60.00"), BebidaRegras.calcularMargemLucro(bebida("5.00", "8.00", HOJE, 1)));
    }

    @Test
    @DisplayName("Margem é zero quando venda e compra são iguais")
    void margemZero() {
        assertEquals(bd("0.00"), BebidaRegras.calcularMargemLucro(bebida("10.00", "10.00", HOJE, 1)));
    }

    @Test
    @DisplayName("Margem negativa quando vende abaixo do preço de compra")
    void margemNegativa() {
        assertEquals(bd("-20.00"), BebidaRegras.calcularMargemLucro(bebida("10.00", "8.00", HOJE, 1)));
    }

    @Test
    @DisplayName("Preço de compra zero lança exceção")
    void margemComPrecoDeCompraZeroLancaExcecao() {
        assertThrows(IllegalArgumentException.class,
                () -> BebidaRegras.calcularMargemLucro(bebida("0.00", "5.00", HOJE, 1)));
    }

    @Test
    @DisplayName("Preço de compra nulo lança exceção")
    void margemComPrecoDeCompraNuloLancaExcecao() {
        assertThrows(IllegalArgumentException.class,
                () -> BebidaRegras.calcularMargemLucro(bebida(null, "5.00", HOJE, 1)));
    }

    // ---------- Validade ----------

    @Test
    @DisplayName("Bebida com validade de ontem está vencida")
    void validadeDeOntemEstaVencida() {
        assertTrue(BebidaRegras.estaVencida(bebida("1", "2", HOJE.minusDays(1), 1), HOJE));
    }

    @Test
    @DisplayName("Bebida que vence hoje ainda não está vencida")
    void validadeDeHojeNaoEstaVencida() {
        assertFalse(BebidaRegras.estaVencida(bebida("1", "2", HOJE, 1), HOJE));
    }

    @Test
    @DisplayName("Bebida que vence em 7 dias gera alerta (limite de 10 dias)")
    void venceEmSeteDiasGeraAlerta() {
        assertTrue(BebidaRegras.proximaDoVencimento(bebida("1", "2", HOJE.plusDays(7), 1), HOJE, 10));
    }

    @Test
    @DisplayName("Bebida que vence em 30 dias não gera alerta (limite de 10 dias)")
    void venceEmTrintaDiasNaoGeraAlerta() {
        assertFalse(BebidaRegras.proximaDoVencimento(bebida("1", "2", HOJE.plusDays(30), 1), HOJE, 10));
    }

    @Test
    @DisplayName("Bebida que vence hoje gera alerta")
    void venceHojeGeraAlerta() {
        assertTrue(BebidaRegras.proximaDoVencimento(bebida("1", "2", HOJE, 1), HOJE, 10));
    }

    @Test
    @DisplayName("Bebida já vencida não é 'próxima do vencimento'")
    void jaVencidaNaoGeraAlertaDeProximidade() {
        assertFalse(BebidaRegras.proximaDoVencimento(bebida("1", "2", HOJE.minusDays(2), 1), HOJE, 10));
    }

    @Test
    @DisplayName("Calcula corretamente os dias para vencer")
    void calculaDiasParaVencer() {
        assertEquals(10L, BebidaRegras.diasParaVencer(bebida("1", "2", HOJE.plusDays(10), 1), HOJE));
    }

    @Test
    @DisplayName("Validade nula lança exceção")
    void validadeNulaLancaExcecao() {
        assertThrows(IllegalArgumentException.class,
                () -> BebidaRegras.estaVencida(bebida("1", "2", null, 1), HOJE));
    }

    // ---------- Estoque ----------

    @Test
    @DisplayName("Estoque igual à quantidade pedida é suficiente")
    void estoqueIgualEhSuficiente() {
        assertTrue(BebidaRegras.estoqueSuficiente(bebida("1", "2", HOJE, 10), 10));
    }

    @Test
    @DisplayName("Estoque menor que a quantidade pedida é insuficiente")
    void estoqueMenorEhInsuficiente() {
        assertFalse(BebidaRegras.estoqueSuficiente(bebida("1", "2", HOJE, 5), 6));
    }

    @Test
    @DisplayName("Baixar estoque subtrai a quantidade vendida")
    void baixarEstoqueSubtraiQuantidade() {
        assertEquals(7, BebidaRegras.baixarEstoque(bebida("1", "2", HOJE, 10), 3));
    }

    @Test
    @DisplayName("Baixar estoque sem saldo lança exceção")
    void baixarEstoqueInsuficienteLancaExcecao() {
        assertThrows(IllegalStateException.class,
                () -> BebidaRegras.baixarEstoque(bebida("1", "2", HOJE, 2), 5));
    }

    @Test
    @DisplayName("Quantidade zero lança exceção")
    void quantidadeZeroLancaExcecao() {
        assertThrows(IllegalArgumentException.class,
                () -> BebidaRegras.estoqueSuficiente(bebida("1", "2", HOJE, 10), 0));
    }
}
