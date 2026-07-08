package br.com.aleystr.algatransito.api.controller;

import br.com.aleystr.algatransito.domain.model.Proprietario;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Arrays;
import java.util.List;

@RestController
public class ProprietarioController {

    @GetMapping("/proprietarios")
    public List<Proprietario> listar() {
        Proprietario proprietario1 = new Proprietario();
        proprietario1.setId(0);
        proprietario1.setNome("Alex");
        proprietario1.setEmail("Alex@gmail.com");
        proprietario1.setTelefone("(+55) 97 4324342345");

        Proprietario proprietario2 = new Proprietario();
        proprietario2.setId(1);
        proprietario2.setNome("Julio");
        proprietario2.setEmail("teste@gmail.com");
        proprietario2.setTelefone("(+55) 87 8797983");

        return Arrays.asList(proprietario1, proprietario2);
    }
}
