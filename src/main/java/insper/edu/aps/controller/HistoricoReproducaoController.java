package insper.edu.aps.controller;

import insper.edu.aps.model.HistoricoReproducao;
import insper.edu.aps.service.HistoricoReproducaoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/historicos")
public class HistoricoReproducaoController {

    private HistoricoReproducaoService historicoService;

    public HistoricoReproducaoController(HistoricoReproducaoService historicoService) {
        this.historicoService = historicoService;
    }

    @GetMapping("/{id}")
    public ResponseEntity<HistoricoReproducao> get(@PathVariable Long id) {
        HistoricoReproducao historico = historicoService.get(id);
        return ResponseEntity.ok(historico);
    }

    @GetMapping
    public ResponseEntity<List<HistoricoReproducao>> getAll() {
        return ResponseEntity.ok(historicoService.getAll());
    }

    // buscar históricos por usuário
    @GetMapping("/usuario/{usuarioId}")
    public ResponseEntity<List<HistoricoReproducao>> getByUsuario(@PathVariable Long usuarioId) {
        return ResponseEntity.ok(historicoService.getByUsuarioId(usuarioId));
    }

    // buscar históricos por música
    @GetMapping("/musica/{musicaId}")
    public ResponseEntity<List<HistoricoReproducao>> getByMusica(@PathVariable Long musicaId) {
        return ResponseEntity.ok(historicoService.getByMusicaId(musicaId));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        historicoService.deletar(id);
        return ResponseEntity.noContent().build();
    }
}
