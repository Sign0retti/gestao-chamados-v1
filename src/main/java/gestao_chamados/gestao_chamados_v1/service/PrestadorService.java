package gestao_chamados.gestao_chamados_v1.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import gestao_chamados.gestao_chamados_v1.model.Prestador;
import gestao_chamados.gestao_chamados_v1.repository.PrestadorRepository;

@Service
public class PrestadorService {
    
    @Autowired
    private PrestadorRepository prestadorRepository;

    public Prestador salvarPrestador(Prestador prestador){
        return prestadorRepository.save(prestador);
    }

    public List<Prestador> listarTodos(){
        return prestadorRepository.findAll();
    }

  public Prestador buscarPorNome(String name) {
    var foundPrestador = prestadorRepository.findByName(name);
    
    if (foundPrestador.isEmpty()) {
        throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Prestador não encontrado");
    }
    
    return foundPrestador.get();
}
    
}
