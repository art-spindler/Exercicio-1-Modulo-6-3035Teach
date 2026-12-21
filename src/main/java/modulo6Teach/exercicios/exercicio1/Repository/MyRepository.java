package modulo6Teach.exercicios.exercicio1.Repository;

import modulo6Teach.exercicios.exercicio1.Model.Produto;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;
import java.util.ArrayList;

@Repository
public class MyRepository {

    private List<Produto> produtosInit = Arrays.asList(new Produto(1L, "First Product",
                    new BigDecimal("19.99")),
            new Produto(2L, "Second Product", new BigDecimal("34.90")));

    private List<Produto> produtos = new ArrayList<>(produtosInit);

    public List<Produto> findAll(){

        return produtos;
    }

    public Produto findById(Long id) {

        return produtos.stream().filter(produto -> produto.getId().equals(id)).findFirst().get();
    }

    public Produto create(Produto produto) {

        produto.setId(produtos.size() + 1L);
        produtos.add(produto);

        return produto;
    }

    public Produto updateNome(Long id, String nome) {

        Produto produtoupdate = produtos.stream().filter(produto -> produto.getId()
                .equals(id)).findFirst().get();

        produtoupdate.setNome(nome);

        return produtoupdate;

    }

    public void delete(Long id){

        Produto produtodelete = produtos.stream().filter(produto -> produto.getId()
                .equals(id)).findFirst().get();

        produtos.remove(produtodelete);

    }


}
