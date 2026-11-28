package br.com.drinkhub.service;

import static org.junit.jupiter.api.Assertions.assertNull;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/** Login com dados incompletos e recusado antes de consultar o banco. */
class LoginServiceTest {

    private final LoginService service = new LoginService();

    @Test
    @DisplayName("Login vazio não autentica")
    void loginVazio() {
        assertNull(service.autenticar("", "123"));
    }

    @Test
    @DisplayName("Senha vazia não autentica")
    void senhaVazia() {
        assertNull(service.autenticar("admin", ""));
    }

    @Test
    @DisplayName("Login nulo não autentica")
    void loginNulo() {
        assertNull(service.autenticar(null, "123"));
    }

    @Test
    @DisplayName("Senha nula não autentica")
    void senhaNula() {
        assertNull(service.autenticar("admin", null));
    }
}
