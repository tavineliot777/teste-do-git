package dev.java10x.CRUD.Emakers.Controller;

import dev.java10x.CRUD.Emakers.Model.Livro;
import dev.java10x.CRUD.Emakers.Service.LivroService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/livros")
public class LivroController {

    @Autowired
    private LivroService livroService;

    //Listar
    @GetMapping
    public List<Livro> listar(){return livroService.Lista();}
    //Criar
    @PostMapping
    public Livro criar(@RequestBody Livro novolivro){return livroService.adicionar(novolivro);}
    //Atualizar
    @PutMapping("/{id}")
    public Livro atualizar(@PathVariable Long id, @RequestBody Livro livro){return livroService.atualizarService(id,livro);}
    //Deletar
    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id){livroService.deletarService(id);}
}
