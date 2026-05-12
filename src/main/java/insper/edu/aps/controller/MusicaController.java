package insper.edu.aps.controller;

import insper.edu.aps.model.Musica;
import insper.edu.aps.service.MusicaService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/musicas")
public class MusicaController {

    private MusicaService musicaService;

    public MusicaController(MusicaService musicaService) {
        this.musicaService = musicaService;
    }

    @PostMapping
    public ResponseEntity<Musica> criar(@RequestBody Musica musica) {
        Musica criada = musicaService.criar(musica);
        return new ResponseEntity<>(criada, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Musica> get(@PathVariable Long id) {
        Musica musica = musicaService.get(id);
        return ResponseEntity.ok(musica);
    }

    @GetMapping
    public ResponseEntity<List<Musica>> getAll() {
        return ResponseEntity.ok(musicaService.getAll());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Musica> atualizar(@PathVariable Long id, @RequestBody Musica musica) {
        Musica atualizada = musicaService.atualizar(id, musica);
        return ResponseEntity.ok(atualizada);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        musicaService.deletar(id);
        return ResponseEntity.noContent().build();
    }

    // endpoint especial: reproduzir música (recebe usuário via header X-USER-ID)
    @PostMapping("/{id}/reproduzir")
    public ResponseEntity<Musica> reproduzir(@PathVariable Long id, @RequestHeader("X-USER-ID") Long usuarioId) {
        Musica musica = musicaService.reproduzir(id, usuarioId);
        return ResponseEntity.ok(musica);
    }
}
