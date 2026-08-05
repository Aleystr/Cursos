package br.com.aleystr.algatransito.domain.service;

import br.com.aleystr.algatransito.domain.exception.NegocioException;
import br.com.aleystr.algatransito.domain.model.Proprietario;
import br.com.aleystr.algatransito.domain.model.StatusVeiculo;
import br.com.aleystr.algatransito.domain.model.Veiculo;
import br.com.aleystr.algatransito.domain.repository.ProprietarioRepository;
import br.com.aleystr.algatransito.domain.repository.VeiculoRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@AllArgsConstructor
@Service
public class RegistroVeiculoService {

    private VeiculoRepository veiculoRepository;
    private RegistroProprietarioService registroProprietarioService;

    @Transactional
    public Veiculo cadastrar (Veiculo novoVeiculo){
        if (novoVeiculo.getId() != null){
            throw new NegocioException("Veiculo a ser cadastrado não deve possuir um codigo");
        }

        boolean placaEmUso = veiculoRepository.findByPlaca(novoVeiculo.getPlaca())
            .filter(veiculo -> !veiculo.equals(novoVeiculo))
            .isPresent();

        if (placaEmUso) {
            throw new NegocioException("Já existe um veículo cadastrado com esta placa");
        }

        Proprietario proprietario = registroProprietarioService.buscar(novoVeiculo.getProprietario().getId());
        novoVeiculo.setProprietario(proprietario);
        novoVeiculo.setStatus(StatusVeiculo.REGULAR);
        novoVeiculo.setDataCadastro(LocalDateTime.now());

        return veiculoRepository.save(novoVeiculo);
    }
}
