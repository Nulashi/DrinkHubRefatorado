package br.com.drinkhub.model;

import java.time.LocalDate;

public class Pedido {

    private LocalDate dataPedido;
    private String formaPagamento;
    private String fornecedor;

    public Pedido() {
    }

    public Pedido(LocalDate dataPedido, String formaPagamento, String fornecedor) {
        this.dataPedido = dataPedido;
        this.formaPagamento = formaPagamento;
        this.fornecedor = fornecedor;
    }

    public LocalDate getDataPedido() {
        return dataPedido;
    }

    public void setDataPedido(LocalDate dataPedido) {
        this.dataPedido = dataPedido;
    }

    public String getFormaPagamento() {
        return formaPagamento;
    }

    public void setFormaPagamento(String formaPagamento) {
        this.formaPagamento = formaPagamento;
    }

    public String getFornecedor() {
        return fornecedor;
    }

    public void setFornecedor(String fornecedor) {
        this.fornecedor = fornecedor;
    }
}