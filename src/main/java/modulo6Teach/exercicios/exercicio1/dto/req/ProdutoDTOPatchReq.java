package modulo6Teach.exercicios.exercicio1.dto.req;

import modulo6Teach.exercicios.exercicio1.Model.Produto;

import java.math.BigDecimal;

public record ProdutoDTOPatchReq(String nome, BigDecimal preco) {

}
