package br.com.drinkhub.service;

import br.com.drinkhub.dao.UsuarioDAO;
import br.com.drinkhub.model.Usuario;

public class LoginService {

    private UsuarioDAO usuarioDAO;


    public LoginService() {
        usuarioDAO = new UsuarioDAO();
    }


    public Usuario autenticar(String login, String senha) {

        try {

            if (login == null || login.isEmpty()
                    || senha == null || senha.isEmpty()) {

                return null;
            }


            return usuarioDAO.buscarLogin(login, senha);


        } catch (Exception e) {

            System.out.println("Erro no login: " + e.getMessage());

            return null;
        }
    }
}