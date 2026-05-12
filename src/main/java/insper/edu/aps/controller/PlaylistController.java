package insper.edu.aps.controller;

import insper.edu.aps.model.Playlist;
import insper.edu.aps.service.PlaylistService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/playlists")
public class PlaylistController {

    private PlaylistService playlistService;

    public PlaylistController(PlaylistService playlistService) {
        this.playlistService = playlistService;
    }

    @PostMapping
    public ResponseEntity<Playlist> criar(@RequestBody Playlist playlist) {
        Playlist criada = playlistService.criar(playlist);
        return new ResponseEntity<>(criada, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Playlist> get(@PathVariable Long id) {
        Playlist playlist = playlistService.get(id);
        return ResponseEntity.ok(playlist);
    }

    @GetMapping
    public ResponseEntity<List<Playlist>> getAll() {
        return ResponseEntity.ok(playlistService.getAll());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Playlist> atualizar(@PathVariable Long id, @RequestBody Playlist playlist) {
        Playlist atualizada = playlistService.atualizar(id, playlist);
        return ResponseEntity.ok(atualizada);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        playlistService.deletar(id);
        return ResponseEntity.noContent().build();
    }

    // endpoint especial: adicionar música à playlist (valida dono via header X-USER-ID)
    @PostMapping("/{playlistId}/musicas/{musicaId}")
    public ResponseEntity<Playlist> adicionarMusica(@PathVariable Long playlistId,
                                                     @PathVariable Long musicaId,
                                                     @RequestHeader("X-USER-ID") Long usuarioId) {
        Playlist playlist = playlistService.adicionarMusica(playlistId, musicaId, usuarioId);
        return ResponseEntity.ok(playlist);
    }
}
