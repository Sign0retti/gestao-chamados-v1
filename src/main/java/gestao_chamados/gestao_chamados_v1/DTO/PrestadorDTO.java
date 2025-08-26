package gestao_chamados.gestao_chamados_v1.DTO;

import java.util.UUID;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class PrestadorDTO {

    private UUID id;
    private String name;
    private String telefone;
    private String placaVeiculo;
    private String chavePix;
    
}
