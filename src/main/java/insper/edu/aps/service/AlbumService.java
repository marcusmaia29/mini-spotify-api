package insper.edu.aps.service;

import insper.edu.aps.model.Album;
import insper.edu.aps.model.Artista;
import insper.edu.aps.repository.AlbumRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AlbumService {

    private AlbumRepository albumRepository;
    private ArtistaService artistaService;

    public AlbumService(AlbumRepository albumRepository, ArtistaService artistaService) {
        this.albumRepository = albumRepository;
        this.artistaService = artistaService;
    }

    public Album criar(Album album) {
        Artista artista = artistaService.get(album.getArtista().getId());
        if (!artista.isAtivo()) {
            throw new RuntimeException("Artista está inativo");
        }
        album.setArtista(artista);
        album.setAtivo(true);
        return albumRepository.save(album);
    }

    public Album get(Long id) {
        return albumRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Álbum não encontrado"));
    }

    public List<Album> getAll() {
        return albumRepository.findByAtivoTrue();
    }

    public Album atualizar(Long id, Album album) {
        Album existe = get(id);
        existe.setTitulo(album.getTitulo());
        existe.setDataLancamento(album.getDataLancamento());
        if (album.getArtista() != null) {
            Artista artista = artistaService.get(album.getArtista().getId());
            existe.setArtista(artista);
        }
        return albumRepository.save(existe);
    }

    public void deletar(Long id) {
        Album existe = get(id);
        existe.setAtivo(false);
        albumRepository.save(existe);
    }
}
