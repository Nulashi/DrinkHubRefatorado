package br.com.drinkhub.service;

import br.com.drinkhub.model.Bebida;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

/**
 * Regras de negocio das bebidas, sem interface grafica e sem banco de dados
 * (principio da responsabilidade unica), o que as torna faceis de testar:
 * margem de lucro, validade (alerta de vencimento) e estoque.
 */
public final class BebidaRegras {

    private static final BigDecimal CEM = new BigDecimal("100");

    private BebidaRegras() {
    }

    /** Margem de lucro em % = (preco de venda - preco de compra) / preco de compra x 100. */
    public static BigDecimal calcularMargemLucro(Bebida bebida) {
        exigirBebida(bebida);
        BigDecimal compra = bebida.getPrecoCompra();
        BigDecimal venda = bebida.getPrecoVenda();
        if (compra == null || compra.signum() <= 0) {
            throw new IllegalArgumentException("Preço de compra deve ser maior que zero!");
        }
        if (venda == null || venda.signum() < 0) {
            throw new IllegalArgumentException("Preço de venda inválido!");
        }
        return venda.subtract(compra)
                .multiply(CEM)
                .divide(compra, 2, RoundingMode.HALF_UP);
    }

    /** Dias entre a data de referencia e a validade (negativo se ja venceu). */
    public static long diasParaVencer(Bebida bebida, LocalDate hoje) {
        exigirBebida(bebida);
        if (bebida.getValidade() == null) {
            throw new IllegalArgumentException("Validade obrigatória!");
        }
        if (hoje == null) {
            throw new IllegalArgumentException("Data de referência obrigatória!");
        }
        return ChronoUnit.DAYS.between(hoje, bebida.getValidade().toLocalDate());
    }

    /** A bebida esta vencida se a validade for anterior a data de referencia. */
    public static boolean estaVencida(Bebida bebida, LocalDate hoje) {
        return diasParaVencer(bebida, hoje) < 0;
    }

    /** Ainda nao venceu, mas vence em ate "diasAlerta" dias (inclusive hoje). */
    public static boolean proximaDoVencimento(Bebida bebida, LocalDate hoje, int diasAlerta) {
        if (diasAlerta < 0) {
            throw new IllegalArgumentException("Os dias de alerta não podem ser negativos!");
        }
        long dias = diasParaVencer(bebida, hoje);
        return dias >= 0 && dias <= diasAlerta;
    }

    /** O estoque atual atende a quantidade pedida? */
    public static boolean estoqueSuficiente(Bebida bebida, int quantidade) {
        exigirBebida(bebida);
        if (quantidade <= 0) {
            throw new IllegalArgumentException("A quantidade deve ser maior que zero!");
        }
        return bebida.getQuantidadeEstoque() >= quantidade;
    }

    /** Novo estoque apos a venda; falha se nao houver estoque suficiente. */
    public static int baixarEstoque(Bebida bebida, int quantidade) {
        if (!estoqueSuficiente(bebida, quantidade)) {
            throw new IllegalStateException("Estoque insuficiente!");
        }
        return bebida.getQuantidadeEstoque() - quantidade;
    }

    private static void exigirBebida(Bebida bebida) {
        if (bebida == null) {
            throw new IllegalArgumentException("Bebida obrigatória!");
        }
    }
}
