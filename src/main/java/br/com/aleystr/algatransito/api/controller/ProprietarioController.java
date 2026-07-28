package br.com.aleystr.algatransito.api.controller;

import br.com.aleystr.algatransito.domain.model.Proprietario;
import br.com.aleystr.algatransito.domain.repository.ProprietarioRepository;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

@AllArgsConstructor
@RestController
public class ProprietarioController {


    private final ProprietarioRepository proprietarioRepository;

    @GetMapping("/proprietarios")
    public List<Proprietario> listar() {
//        return proprietarioRepository.findByNomeContaining("n");
        return proprietarioRepository.findAll();
    }

    @GetMapping("/proprietarios/{proprietarioId}")
    public Proprietario buscar(@PathVariable Long proprietarioId){
        Optional<Proprietario> proprietario = proprietarioRepository.findById(proprietarioId);
        return proprietario.orElse(null);
    }
}
