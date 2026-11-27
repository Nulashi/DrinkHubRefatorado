package br.com.drinkhub.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import br.com.drinkhub.model.Bebida;
import java.math.BigDecimal;
import java.sql.Date;
import java.time.LocalDate;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/** Valida as regras de campos obrigatorios do cadastro de bebidas (nao acessa o banco). */
class BebidaServiceTest {

    private final BebidaService service = new BebidaService();

    private Bebida bebidaValida() {
        return new Bebida("Coca-Cola", "Coca-Cola", "Refrigerante",
                Date.valueOf(LocalDate.of(2027, 1, 1)),
                new BigDecimal("5.00"), new BigDecimal("9.49"), 20, 1);
    }

    private void assertErro(Bebida bebida, String mensagemEsperada) {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> service.cadastrar(bebida));
        assertEquals(mensagemEsperada, ex.getMessage());
    }

    @Test
    @DisplayName("Nome vazio é rejeitado")
    void nomeVazio() {
        Bebida b = bebidaValida();
        b.setNome("");
        assertErro(b, "Nome da bebida obrigatório!");
    }

    @Test
    @DisplayName("Nome nulo é rejeitado")
    void nomeNulo() {
        Bebida b = bebidaValida();
        b.setNome(null);
        assertErro(b, "Nome da bebida obrigatório!");
    }

    @Test
    @DisplayName("Marca vazia é rejeitada")
    void marcaVazia() {
        Bebida b = bebidaValida();
        b.setMarca("");
        assertErro(b, "Marca da bebida obrigatória!");
    }

    @Test
    @DisplayName("Tipo vazio é rejeitado")
    void tipoVazio() {
        Bebida b = bebidaValida();
        b.setTipo("");
        assertErro(b, "Tipo da bebida obrigatório!");
    }

    @Test
    @DisplayName("Validade nula é rejeitada")
    void validadeNula() {
        Bebida b = bebidaValida();
        b.setValidade(null);
        assertErro(b, "Validade obrigatória!");
    }

    @Test
    @DisplayName("Preço de venda nulo é rejeitado")
    void precoVendaNulo() {
        Bebida b = bebidaValida();
        b.setPrecoVenda(null);
        assertErro(b, "Preço de venda obrigatório!");
    }
}
