package dev.java10x.CRUD.Emakers.Service;

import dev.java10x.CRUD.Emakers.Model.Pessoa;
import dev.java10x.CRUD.Emakers.Repository.PessoaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class PessoaService {

    @Autowired
    private PessoaRepository pessoaRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public List <Pessoa> lista() {return pessoaRepository.findAll();}

    public Pessoa adicionar(Pessoa pessoa) {
        String senhaCriptografada = passwordEncoder.encode(pessoa.getSenha());
        pessoa.setSenha(senhaCriptografada);
        return pessoaRepository.save(pessoa);
    }

    public Pessoa atualizarService(Long id, Pessoa pessoaNova){return pessoaRepository.findById(id).map(PessoaExistente ->{


        PessoaExistente.setNome(pessoaNova.getNome());
        PessoaExistente.setEmail(pessoaNova.getEmail());
        PessoaExistente.setSenha(pessoaNova.getSenha());

        return pessoaRepository.save(PessoaExistente);
    })

            .orElseThrow(() -> new RuntimeException("Pessoa não encontrada ou não existe!"));

    }

    public void deletarService(Long id) {
        if (!pessoaRepository.existsById(id)) {
            throw new RuntimeException("Pessoa não encontrada com o ID: " + id);
        }
        pessoaRepository.deleteById(id);
    }
}
