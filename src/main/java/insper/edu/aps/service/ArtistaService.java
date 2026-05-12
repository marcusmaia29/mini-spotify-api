package insper.edu.aps.service;

import insper.edu.aps.model.Artista;
import insper.edu.aps.repository.ArtistaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ArtistaService {

    private ArtistaRepository artistaRepository;

    public ArtistaService(ArtistaRepository artistaRepository) {
        this.artistaRepository = artistaRepository;
    }

    public Artista criar(Artista artista) {
        artista.setAtivo(true);
        return artistaRepository.save(artista);
    }

    public Artista get(Long id) {
        return artistaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Artista não encontrado"));
    }

    public List<Artista> getAll() {
        return artistaRepository.findByAtivoTrue();
    }

    public Artista atualizar(Long id, Artista artista) {
        Artista existe = get(id);
        existe.setNome(artista.getNome());
        existe.setGeneroMusical(artista.getGeneroMusical());
        existe.setPaisOrigem(artista.getPaisOrigem());
        return artistaRepository.save(existe);
    }

    public void deletar(Long id) {
        Artista existe = get(id);
        existe.setAtivo(false);
        artistaRepository.save(existe);
    }
}
