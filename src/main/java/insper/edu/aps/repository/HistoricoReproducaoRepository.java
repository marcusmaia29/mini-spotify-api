package insper.edu.aps.repository;

import insper.edu.aps.model.HistoricoReproducao;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface HistoricoReproducaoRepository extends JpaRepository<HistoricoReproducao, Long> {
    List<HistoricoReproducao> findByUsuarioId(Long usuarioId);
    List<HistoricoReproducao> findByMusicaId(Long musicaId);
}
