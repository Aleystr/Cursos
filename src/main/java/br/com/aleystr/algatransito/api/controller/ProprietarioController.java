package br.com.aleystr.algatransito.api.controller;

import br.com.aleystr.algatransito.domain.exception.NegocioException;
import br.com.aleystr.algatransito.domain.model.Proprietario;
import br.com.aleystr.algatransito.domain.repository.ProprietarioRepository;
import br.com.aleystr.algatransito.domain.service.RegistroProprietarioService;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

@AllArgsConstructor
@RestController
public class ProprietarioController {

    private RegistroProprietarioService registroProprietarioService;
    private final ProprietarioRepository proprietarioRepository;

    @GetMapping("/proprietarios")
    public List<Proprietario> listar() {
//        return proprietarioRepository.findByNomeContaining("n");
        return proprietarioRepository.findAll();
    }

    @GetMapping("/proprietarios/{proprietarioId}")
    public ResponseEntity <Proprietario> buscar(@PathVariable Long proprietarioId){
        return proprietarioRepository.findById(proprietarioId)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Proprietario adicionar(@Valid @RequestBody Proprietario proprietario){
        return registroProprietarioService.salvar(proprietario);
    }

    @PutMapping("/proprietarios/{proprietarioId}")
    public ResponseEntity<Proprietario> atualizar (@Valid  @PathVariable Long proprietarioId,
                                                   @RequestBody Proprietario proprietario) {
        if (!proprietarioRepository.existsById(proprietarioId)) {
            return  ResponseEntity.notFound().build();
        }
        proprietario.setId(proprietarioId);
        Proprietario proprietarioAtualizado = registroProprietarioService.salvar(proprietario);

        return ResponseEntity.ok(proprietarioAtualizado);
    }

    @DeleteMapping("/proprietarios/{proprietarioId}")
    public  ResponseEntity <Void> remover(@PathVariable Long proprietarioId) {
        if (!proprietarioRepository.existsById(proprietarioId)) {
            return ResponseEntity.notFound().build();
        }
        registroProprietarioService.excluir(proprietarioId);
        return ResponseEntity.noContent().build();
    }

    @ExceptionHandler
    public ResponseEntity<String> capturar (NegocioException e){
        return  ResponseEntity.badRequest().body(e.getMessage());
    }
}
