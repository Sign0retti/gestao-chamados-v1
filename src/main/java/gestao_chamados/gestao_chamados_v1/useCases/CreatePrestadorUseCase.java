package gestao_chamados.gestao_chamados_v1.useCases;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import gestao_chamados.gestao_chamados_v1.DTO.PrestadorDTO;
import gestao_chamados.gestao_chamados_v1.model.PrestadorModel;
import gestao_chamados.gestao_chamados_v1.repository.PrestadorRepository;

@Service
public class CreatePrestadorUseCase {
    
    @Autowired
    PrestadorRepository prestadorRepository;

    public PrestadorDTO execute(PrestadorModel prestadorModel) {

        var existingPrestador = this.prestadorRepository.findByName(prestadorModel.getNome());
        if (existingPrestador.isPresent()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Já existe um prestador com este nome.");
        }

        var prestadorSaved = this.prestadorRepository.save(prestadorModel);

        return new PrestadorDTO(
            prestadorSaved.getId(),
            prestadorSaved.getNome(),
            prestadorSaved.getTelefone(),
            prestadorSaved.getPlacaVeiculo(),
            prestadorSaved.getChavePix()
        );
    }
}
