package modulo6Teach.exercicios.exercicio1.Service;


import modulo6Teach.exercicios.exercicio1.Model.Produto;
import modulo6Teach.exercicios.exercicio1.Repository.MyRepository;
import modulo6Teach.exercicios.exercicio1.dto.req.ProdutoDTOPatchReq;
import modulo6Teach.exercicios.exercicio1.dto.res.ProdutoDTORes;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MyService {

    @Autowired
    private MyRepository myRepository;

    public List<ProdutoDTORes> findAll(){
        List<Produto> list = this.myRepository.findAll();

        list.forEach(System.out::println);

        return list.stream().map(ProdutoDTORes::modelToDTO).toList();
    }

    public ProdutoDTORes findById(Long id){

        Produto Produto = (this.myRepository.findById(id));

        System.out.println(Produto);

        return ProdutoDTORes.modelToDTO(Produto);

    }

    public ProdutoDTORes create(Produto Produto) {

        Produto ProdutoRes =  this.myRepository.create(Produto);

        return ProdutoDTORes.modelToDTO(ProdutoRes);

    }

    public ProdutoDTORes updateNome(Long id, ProdutoDTOPatchReq produtoDTOPatchReq) {

        Produto produtoRes = this.myRepository.updateNome(id, produtoDTOPatchReq.nome());

        return ProdutoDTORes.modelToDTO(produtoRes);
    }

    public void delete(Long id) {

        myRepository.delete(id);
    }


}
