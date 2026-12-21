package modulo6Teach.exercicios.exercicio1.dto.req;

import modulo6Teach.exercicios.exercicio1.Model.Produto;

import java.math.BigDecimal;

public record ProdutoDTOReq(String nome, BigDecimal preco) {

    public Produto dtoToModel(){

        return new Produto(this.nome(), this.preco());
    }


    public Produto dtoToModel(Long id){

        return new Produto(id, this.nome(), this.preco());
    }
}

