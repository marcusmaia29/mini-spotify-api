package insper.edu.aps.service;

import insper.edu.aps.model.Musica;
import insper.edu.aps.model.Playlist;
import insper.edu.aps.model.Usuario;
import insper.edu.aps.repository.PlaylistRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class PlaylistService {

    private PlaylistRepository playlistRepository;
    private UsuarioService usuarioService;
    private MusicaService musicaService;

    public PlaylistService(PlaylistRepository playlistRepository, UsuarioService usuarioService,
                           MusicaService musicaService) {
        this.playlistRepository = playlistRepository;
        this.usuarioService = usuarioService;
        this.musicaService = musicaService;
    }

    public Playlist criar(Playlist playlist) {
        Usuario usuario = usuarioService.get(playlist.getUsuario().getId());
        if (!usuario.isAtivo()) {
            throw new RuntimeException("Usuário está inativo");
        }
        playlist.setUsuario(usuario);
        playlist.setDataCriacao(LocalDateTime.now());
        playlist.setAtivo(true);
        if (playlist.getMusicas() == null) {
            playlist.setMusicas(new ArrayList<>());
        }
        return playlistRepository.save(playlist);
    }

    public Playlist get(Long id) {
        return playlistRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Playlist não encontrada"));
    }

    public List<Playlist> getAll() {
        return playlistRepository.findByAtivoTrue();
    }

    public Playlist atualizar(Long id, Playlist playlist) {
        Playlist existe = get(id);
        existe.setNome(playlist.getNome());
        existe.setPublica(playlist.isPublica());
        return playlistRepository.save(existe);
    }

    public void deletar(Long id) {
        Playlist existe = get(id);
        existe.setAtivo(false);
        playlistRepository.save(existe);
    }

    public Playlist adicionarMusica(Long playlistId, Long musicaId, Long usuarioId) {
        Playlist playlist = get(playlistId);
        if (!playlist.isAtivo()) {
            throw new RuntimeException("Playlist está inativa");
        }

        if (!playlist.getUsuario().getId().equals(usuarioId)) {
            throw new RuntimeException("Apenas o dono da playlist pode adicionar músicas");
        }

        Musica musica = musicaService.get(musicaId);
        if (!musica.isAtivo()) {
            throw new RuntimeException("Música está inativa");
        }

        boolean jaTem = playlist.getMusicas().stream()
                .anyMatch(m -> m.getId().equals(musica.getId()));
        if (jaTem) {
            throw new RuntimeException("Música já está na playlist");
        }

        playlist.getMusicas().add(musica);
        return playlistRepository.save(playlist);
    }
}
