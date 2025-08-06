package dev.java10x.CRUD.Emakers;

import dev.java10x.CRUD.Emakers.Controller.PessoaController;
import dev.java10x.CRUD.Emakers.Model.Pessoa;
import dev.java10x.CRUD.Emakers.Service.PessoaService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

@SpringBootApplication
public class CrudEmakersApplication {

	public static void main(String[] args) {
		SpringApplication.run(CrudEmakersApplication.class, args);

        System.out.println(new BCryptPasswordEncoder().encode("senha123"));

	}

}
