package br.com.drinkhub.main;

import br.com.drinkhub.model.Bebida;
import br.com.drinkhub.service.BebidaService;
import java.math.BigDecimal;
import java.sql.Date;
import java.time.LocalDate;

public class Main {

    public static void main(String[] args) {

        try {

            Bebida bebida = new Bebida();

            bebida.setNome("Coca-Cola");
            bebida.setMarca("Coca-Cola");
            bebida.setTipo("Refrigerante");
            bebida.setValidade(Date.valueOf(LocalDate.of(2027, 1, 1)));
            bebida.setPrecoVenda(new BigDecimal("9.49"));


            BebidaService service = new BebidaService();

            service.cadastrar(bebida);


            System.out.println("Bebida cadastrada com sucesso!");


        } catch (Exception e) {

            System.out.println("Erro: " + e.getMessage());

        }
    }
}