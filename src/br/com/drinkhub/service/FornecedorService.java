package br.com.drinkhub.service;

import br.com.drinkhub.dao.FornecedorDAO;
import br.com.drinkhub.model.Fornecedor;
import java.sql.SQLException;
import java.util.ArrayList;

public class FornecedorService {

    private FornecedorDAO fornecedorDAO;

    public FornecedorService() {
        this.fornecedorDAO = new FornecedorDAO();
    }


    public void cadastrar(Fornecedor fornecedor) throws SQLException {

        if (fornecedor.getNome() == null || fornecedor.getNome().isEmpty()) {
            throw new IllegalArgumentException("Nome do fornecedor obrigatório!");
        }

        if (fornecedor.getCnpj() == null || fornecedor.getCnpj().isEmpty()) {
            throw new IllegalArgumentException("CNPJ obrigatório!");
        }

        if (fornecedor.getEndereco() == null || fornecedor.getEndereco().isEmpty()) {
            throw new IllegalArgumentException("Endereço obrigatório!");
        }

        if (fornecedor.getContato() == null || fornecedor.getContato().isEmpty()) {
            throw new IllegalArgumentException("Contato obrigatório!");
        }


        fornecedorDAO.cadastrar(fornecedor);
    }


    public ArrayList<Fornecedor> listar() throws SQLException {

        return fornecedorDAO.listar();

    }


    public void atualizar(Fornecedor fornecedor) throws SQLException {

        if (fornecedor.getCnpj() == null || fornecedor.getCnpj().isEmpty()) {
            throw new IllegalArgumentException("CNPJ obrigatório!");
        }

        fornecedorDAO.atualizar(fornecedor);
    }


    public void excluir(String cnpj) throws SQLException {

        if (cnpj == null || cnpj.isEmpty()) {
            throw new IllegalArgumentException("CNPJ obrigatório!");
        }

        fornecedorDAO.excluir(cnpj);
    }
}