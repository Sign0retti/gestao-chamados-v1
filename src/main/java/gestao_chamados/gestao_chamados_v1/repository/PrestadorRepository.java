package gestao_chamados.gestao_chamados_v1.repository;

import java.util.List;
import java.util.Optional;

import gestao_chamados.gestao_chamados_v1.model.PrestadorModel;

public interface PrestadorRepository extends JpaRepository<PrestadorModel>{

    PrestadorModel save(PrestadorModel prestador);

    Optional<PrestadorModel>findByName(String name);

    List<PrestadorModel> findAll();

}
