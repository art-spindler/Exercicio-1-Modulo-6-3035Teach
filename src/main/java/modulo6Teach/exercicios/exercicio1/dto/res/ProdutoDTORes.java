package modulo6Teach.exercicios.exercicio1.dto.res;

import modulo6Teach.exercicios.exercicio1.Model.Produto;

import java.math.BigDecimal;

public record ProdutoDTORes(Long id, String nome, BigDecimal preco) {

    public static ProdutoDTORes modelToDTO(Produto produto){

        return new ProdutoDTORes(produto.getId(), produto.getNome(), produto.getPreco());

    }

}
