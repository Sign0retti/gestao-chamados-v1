package gestao_chamados.gestao_chamados_v1.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import gestao_chamados.gestao_chamados_v1.model.PrestadorModel;
import gestao_chamados.gestao_chamados_v1.useCases.CreatePrestadorUseCase;
import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
@RequestMapping("/prestadores")
public class PrestadorController {
    
    @Autowired
    private CreatePrestadorUseCase createPrestadorUseCase;

    @PostMapping("/")
    public ResponseEntity<Object> criarPrestador(@Valid @RequestBody PrestadorModel prestadorModel) {
        try {
            var result = this.createPrestadorUseCase.execute(prestadorModel);
            return ResponseEntity.ok().body(result);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}
