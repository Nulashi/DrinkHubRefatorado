package br.com.drinkhub.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import br.com.drinkhub.model.Fornecedor;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/** Valida as regras de campos obrigatorios do cadastro de fornecedores (nao acessa o banco). */
class FornecedorServiceTest {

    private final FornecedorService service = new FornecedorService();

    private Fornecedor fornecedorValido() {
        return new Fornecedor("Distribuidora Bom Gole", "12.345.678/0001-90",
                "Av. Central, 500", "(43) 3333-0000");
    }

    private void assertErro(Fornecedor fornecedor, String mensagemEsperada) {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> service.cadastrar(fornecedor));
        assertEquals(mensagemEsperada, ex.getMessage());
    }

    @Test
    @DisplayName("Nome vazio é rejeitado")
    void nomeVazio() {
        Fornecedor f = fornecedorValido();
        f.setNome("");
        assertErro(f, "Nome do fornecedor obrigatório!");
    }

    @Test
    @DisplayName("CNPJ vazio é rejeitado")
    void cnpjVazio() {
        Fornecedor f = fornecedorValido();
        f.setCnpj("");
        assertErro(f, "CNPJ obrigatório!");
    }

    @Test
    @DisplayName("Endereço vazio é rejeitado")
    void enderecoVazio() {
        Fornecedor f = fornecedorValido();
        f.setEndereco("");
        assertErro(f, "Endereço obrigatório!");
    }

    @Test
    @DisplayName("Contato vazio é rejeitado")
    void contatoVazio() {
        Fornecedor f = fornecedorValido();
        f.setContato("");
        assertErro(f, "Contato obrigatório!");
    }

    @Test
    @DisplayName("Atualizar sem CNPJ é rejeitado")
    void atualizarSemCnpj() {
        Fornecedor f = fornecedorValido();
        f.setCnpj(null);
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () -> service.atualizar(f));
        assertEquals("CNPJ obrigatório!", ex.getMessage());
    }

    @Test
    @DisplayName("Excluir sem informar o CNPJ é rejeitado")
    void excluirSemCnpj() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () -> service.excluir(""));
        assertEquals("CNPJ obrigatório!", ex.getMessage());
    }
}
