package br.com.drinkhub.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import br.com.drinkhub.model.Cliente;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/** Valida as regras de campos obrigatorios do cadastro de clientes (nao acessa o banco). */
class ClienteServiceTest {

    private final ClienteService service = new ClienteService();

    private Cliente clienteValido() {
        return new Cliente("Maria Silva", "(43) 99999-0000", "Rua das Flores, 100", "123.456.789-00");
    }

    private void assertErro(Cliente cliente, String mensagemEsperada) {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> service.cadastrar(cliente));
        assertEquals(mensagemEsperada, ex.getMessage());
    }

    @Test
    @DisplayName("Nome vazio é rejeitado")
    void nomeVazio() {
        Cliente c = clienteValido();
        c.setNome("");
        assertErro(c, "Nome obrigatório!");
    }

    @Test
    @DisplayName("Telefone vazio é rejeitado")
    void telefoneVazio() {
        Cliente c = clienteValido();
        c.setTelefone("");
        assertErro(c, "Telefone obrigatório!");
    }

    @Test
    @DisplayName("Endereço vazio é rejeitado")
    void enderecoVazio() {
        Cliente c = clienteValido();
        c.setEndereco("");
        assertErro(c, "Endereço obrigatório!");
    }

    @Test
    @DisplayName("CPF vazio é rejeitado")
    void cpfVazio() {
        Cliente c = clienteValido();
        c.setCpf("");
        assertErro(c, "CPF obrigatório!");
    }

    @Test
    @DisplayName("Excluir sem informar o CPF é rejeitado")
    void excluirSemCpf() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () -> service.excluir(""));
        assertEquals("CPF obrigatório!", ex.getMessage());
    }

    @Test
    @DisplayName("Atualizar sem CPF é rejeitado")
    void atualizarSemCpf() {
        Cliente c = clienteValido();
        c.setCpf(null);
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () -> service.atualizar(c));
        assertEquals("CPF obrigatório!", ex.getMessage());
    }
}
