package insper.edu.aps.repository;

import insper.edu.aps.model.Musica;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MusicaRepository extends JpaRepository<Musica, Long> {
    List<Musica> findByAtivoTrue();
    List<Musica> findByAtivoTrueOrderByTotalReproducoesDesc();
}
