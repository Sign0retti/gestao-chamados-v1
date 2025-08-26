package gestao_chamados.gestao_chamados_v1.model;

import java.util.UUID;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

@Data
@Entity(name = "Prestador")
public class PrestadorModel {

    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @NotNull(message = "O campo nome não pode ser vazio.")
    private String nome;

    @Pattern(regexp = "^\\(?[1-9]{2}\\)? ?(?:[2-8]|9[0-9])[0-9]{3}\\-?[0-9]{4}$",message = "Telefone inválido! Insira um telefone com (DDD) XXXXX-XXXX.")
    private String telefone;
    
    private String placaVeiculo;
    private String chavePix;
    
}
