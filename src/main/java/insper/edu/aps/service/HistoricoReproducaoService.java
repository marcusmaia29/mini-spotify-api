package insper.edu.aps.service;

import insper.edu.aps.model.HistoricoReproducao;
import insper.edu.aps.repository.HistoricoReproducaoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class HistoricoReproducaoService {

    private HistoricoReproducaoRepository historicoRepository;

    public HistoricoReproducaoService(HistoricoReproducaoRepository historicoRepository) {
        this.historicoRepository = historicoRepository;
    }

    public HistoricoReproducao criar(HistoricoReproducao historico) {
        return historicoRepository.save(historico);
    }

    public HistoricoReproducao get(Long id) {
        return historicoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Histórico de reprodução não encontrado"));
    }

    public List<HistoricoReproducao> getAll() {
        return historicoRepository.findAll();
    }

    public List<HistoricoReproducao> getByUsuarioId(Long usuarioId) {
        return historicoRepository.findByUsuarioId(usuarioId);
    }

    public List<HistoricoReproducao> getByMusicaId(Long musicaId) {
        return historicoRepository.findByMusicaId(musicaId);
    }

    public void deletar(Long id) {
        HistoricoReproducao existe = get(id);
        historicoRepository.delete(existe);
    }
}
