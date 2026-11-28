package br.com.drinkhub.service;

import br.com.drinkhub.dao.ClienteDAO;
import br.com.drinkhub.model.Cliente;
import java.sql.SQLException;
import java.util.ArrayList;

public class ClienteService {

    private ClienteDAO clienteDAO;

    public ClienteService() {
        this.clienteDAO = new ClienteDAO();
    }


    public void cadastrar(Cliente cliente) throws SQLException {

        if (cliente.getNome() == null || cliente.getNome().isEmpty()) {
            throw new IllegalArgumentException("Nome obrigatório!");
        }

        if (cliente.getTelefone() == null || cliente.getTelefone().isEmpty()) {
            throw new IllegalArgumentException("Telefone obrigatório!");
        }

        if (cliente.getEndereco() == null || cliente.getEndereco().isEmpty()) {
            throw new IllegalArgumentException("Endereço obrigatório!");
        }

        if (cliente.getCpf() == null || cliente.getCpf().isEmpty()) {
            throw new IllegalArgumentException("CPF obrigatório!");
        }


        clienteDAO.cadastrar(cliente);
    }


    public ArrayList<Cliente> listar() throws SQLException {

        return clienteDAO.listar();

    }


    public void excluir(String cpf) throws SQLException {

        if (cpf == null || cpf.isEmpty()) {
            throw new IllegalArgumentException("CPF obrigatório!");
        }

        clienteDAO.excluir(cpf);
    }


    public void atualizar(Cliente cliente) throws SQLException {

        if (cliente.getCpf() == null || cliente.getCpf().isEmpty()) {
            throw new IllegalArgumentException("CPF obrigatório!");
        }

        clienteDAO.atualizar(cliente);
    }
}