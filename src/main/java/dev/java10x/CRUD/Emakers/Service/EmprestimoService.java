package dev.java10x.CRUD.Emakers.Service;

import dev.java10x.CRUD.Emakers.Model.Emprestimo;
import dev.java10x.CRUD.Emakers.Model.Livro;
import dev.java10x.CRUD.Emakers.Model.Pessoa;
import dev.java10x.CRUD.Emakers.Repository.EmprestimoRepository;
import dev.java10x.CRUD.Emakers.Repository.LivroRepository;
import dev.java10x.CRUD.Emakers.Repository.PessoaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.LocalDate;
import java.util.Optional;

@Service
public class EmprestimoService {

    @Autowired
    private EmprestimoRepository emprestimoRepository;

    @Autowired
    private PessoaRepository pessoaRepository;

    @Autowired
    private LivroRepository livroRepository;

    public ResponseEntity<String> registrarEmprestimo(
            @RequestParam Long pessoaId,
            @RequestParam Long livroId
    ) {
        // Buscar pessoa e livro pelo ID
        Pessoa pessoa = pessoaRepository.findById(pessoaId)
                .orElseThrow(() -> new RuntimeException("Pessoa não encontrada"));

        Livro livro = livroRepository.findById(livroId)
                .orElseThrow(() -> new RuntimeException("Livro não encontrado"));

        // Criar o empréstimo
        Emprestimo emprestimo = new Emprestimo();
        emprestimo.setPessoa(pessoa);
        emprestimo.setLivro(livro);
        emprestimo.setDataEmprestimo(LocalDate.now());
        emprestimo.setDevolvido(false);

        // Salvar no banco
        emprestimoRepository.save(emprestimo);

        return ResponseEntity.ok("Empréstimo registrado com sucesso!");
    }

    public ResponseEntity<String> registrarDevoluçao(@PathVariable Long emprestimoId){


        Optional<Emprestimo> emprestimoOptional = emprestimoRepository.findById(emprestimoId);

        Emprestimo emprestimo = emprestimoOptional.get();

        emprestimo.setDataDevolucao(LocalDate.now());
        emprestimo.setDevolvido(true);

        emprestimoRepository.save(emprestimo);

        return ResponseEntity.ok("Devolução registrada com sucesso!");

    }


    public ResponseEntity<String> deletarEmprestimo(Long id) {
        if (!emprestimoRepository.existsById(id)) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Empréstimo não encontrado");
        }



        emprestimoRepository.deleteById(id);
        return ResponseEntity.ok("Empréstimo deletado com sucesso!");
    }
}
