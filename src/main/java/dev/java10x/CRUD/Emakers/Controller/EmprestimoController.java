package dev.java10x.CRUD.Emakers.Controller;


import dev.java10x.CRUD.Emakers.Model.Pessoa;
import dev.java10x.CRUD.Emakers.Service.EmprestimoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/emprestimos")
public class EmprestimoController {


   private EmprestimoService emprestimoService;

    public EmprestimoController(EmprestimoService emprestimoService) {
        this.emprestimoService = emprestimoService;
    }

    @PostMapping("/registrar")
    public ResponseEntity<String> registrarEmprestimo(
            @RequestParam Long pessoaId,
            @RequestParam Long livroId
    ) {
        emprestimoService.registrarEmprestimo(pessoaId, livroId);
        return ResponseEntity.ok("Empréstimo registrado com sucesso!");
    }

    @PostMapping("/devolver/{emprestimoId}")
    public ResponseEntity<String> devolverEmprestimo(
            @PathVariable Long emprestimoId

    ){
        emprestimoService.registrarDevoluçao(emprestimoId);
        return ResponseEntity.ok("Emprestimo devolvido com sucesso!");

    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deletar(@PathVariable Long id){return emprestimoService.deletarEmprestimo(id);}
}
