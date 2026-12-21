package modulo6Teach.exercicios.exercicio1.Controller;

import modulo6Teach.exercicios.exercicio1.Model.Produto;
import modulo6Teach.exercicios.exercicio1.Service.MyService;
import modulo6Teach.exercicios.exercicio1.dto.req.ProdutoDTOPatchReq;
import modulo6Teach.exercicios.exercicio1.dto.res.ProdutoDTORes;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;
import java.util.List;


@RestController
@RequestMapping("/produtos")
public class MyController {

    @Autowired
    private MyService myService;

    @GetMapping
    public ResponseEntity<List<ProdutoDTORes>> findAll(){
        List<ProdutoDTORes> list =  this.myService.findAll();

        return ResponseEntity.ok(list);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProdutoDTORes> findByID(@PathVariable("id") Long id){
        ProdutoDTORes produto = this.myService.findById(id);

        return ResponseEntity.ok(produto);
    }

    @PutMapping
    public ResponseEntity<ProdutoDTORes> create(@RequestBody Produto produto, UriComponentsBuilder uribuilder){

        ProdutoDTORes newBook = this.myService.create(produto);
        URI uri = uribuilder.path("/produtos/{id}").buildAndExpand(newBook.id()).toUri();
        return ResponseEntity.created(uri).body(newBook);

    }

    @PatchMapping("/{id}")
    public ResponseEntity<ProdutoDTORes> updateNome(@PathVariable("id") Long id, @RequestBody
    ProdutoDTOPatchReq produtoDTOPatchReq){

        ProdutoDTORes produto = this.myService.updateNome(id, produtoDTOPatchReq);

        return ResponseEntity.ok(produto);

    }

    @DeleteMapping("/{id}")
    public ResponseEntity delete(@PathVariable("id") Long id){

        this.myService.delete(id);

        return ResponseEntity.noContent().build();
    }

}
