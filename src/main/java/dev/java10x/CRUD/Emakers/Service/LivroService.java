package dev.java10x.CRUD.Emakers.Service;
import java.util.List;
import dev.java10x.CRUD.Emakers.Model.Livro;
import dev.java10x.CRUD.Emakers.Repository.LivroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class LivroService {

    @Autowired
    private LivroRepository livroRepository;

    //Listar
    public List<Livro> Lista(){ return livroRepository.findAll();}
    //Criar
    public Livro adicionar(Livro novolivro){return livroRepository.save(novolivro);}
    //Atualizar
    public Livro atualizarService(Long id,Livro livroatualizado){



        return livroRepository.findById(id).map(LivroExistente ->{


            LivroExistente.setTitulo(livroatualizado.getTitulo());
            LivroExistente.setAutor(livroatualizado.getAutor());

            return livroRepository.save(LivroExistente);
        })
                .orElseThrow(() -> new RuntimeException("Livro não encontrado ou não existe!"));

    }

    public void deletarService(Long id) {

        if (!livroRepository.existsById(id)) {

           throw new RuntimeException("Livro com o id " + id + " não encontrado");

        }

       livroRepository.deleteById(id);

    }

}
