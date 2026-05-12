package insper.edu.aps.service;

import insper.edu.aps.model.Artista;
import insper.edu.aps.model.Album;
import insper.edu.aps.model.HistoricoReproducao;
import insper.edu.aps.model.Musica;
import insper.edu.aps.model.Usuario;
import insper.edu.aps.repository.MusicaRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class MusicaService {

    private MusicaRepository musicaRepository;
    private UsuarioService usuarioService;
    private ArtistaService artistaService;
    private AlbumService albumService;
    private HistoricoReproducaoService historicoService;

    public MusicaService(MusicaRepository musicaRepository, UsuarioService usuarioService,
                         ArtistaService artistaService, AlbumService albumService,
                         HistoricoReproducaoService historicoService) {
        this.musicaRepository = musicaRepository;
        this.usuarioService = usuarioService;
        this.artistaService = artistaService;
        this.albumService = albumService;
        this.historicoService = historicoService;
    }

    public Musica criar(Musica musica) {
        Artista artista = artistaService.get(musica.getArtista().getId());
        if (!artista.isAtivo()) {
            throw new RuntimeException("Artista está inativo");
        }

        Album album = albumService.get(musica.getAlbum().getId());
        if (!album.isAtivo()) {
            throw new RuntimeException("Álbum está inativo");
        }

        musica.setArtista(artista);
        musica.setAlbum(album);
        musica.setTotalReproducoes(0);
        musica.setAtivo(true);
        return musicaRepository.save(musica);
    }

    public Musica get(Long id) {
        return musicaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Música não encontrada"));
    }

    public List<Musica> getAll() {
        return musicaRepository.findByAtivoTrue();
    }

    public Musica atualizar(Long id, Musica musica) {
        Musica existe = get(id);
        existe.setTitulo(musica.getTitulo());
        existe.setDuracaoSegundos(musica.getDuracaoSegundos());
        existe.setNumeroFaixa(musica.getNumeroFaixa());
        if (musica.getAlbum() != null) {
            Album album = albumService.get(musica.getAlbum().getId());
            existe.setAlbum(album);
        }
        if (musica.getArtista() != null) {
            Artista artista = artistaService.get(musica.getArtista().getId());
            existe.setArtista(artista);
        }
        return musicaRepository.save(existe);
    }

    public void deletar(Long id) {
        Musica existe = get(id);
        existe.setAtivo(false);
        musicaRepository.save(existe);
    }

    public Musica reproduzir(Long musicaId, Long usuarioId) {
        Usuario usuario = usuarioService.get(usuarioId);
        if (!usuario.isAtivo()) {
            throw new RuntimeException("Usuário está inativo, reprodução bloqueada");
        }

        Musica musica = get(musicaId);
        if (!musica.isAtivo()) {
            throw new RuntimeException("Música está inativa");
        }

        musica.setTotalReproducoes(musica.getTotalReproducoes() + 1);
        musicaRepository.save(musica);

        HistoricoReproducao historico = new HistoricoReproducao();
        historico.setUsuario(usuario);
        historico.setMusica(musica);
        historico.setDataReproducao(LocalDateTime.now());
        historicoService.criar(historico);

        return musica;
    }
}
