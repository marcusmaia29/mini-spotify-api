package insper.edu.aps.service;

import insper.edu.aps.dto.MusicaTopDTO;
import insper.edu.aps.model.Musica;
import insper.edu.aps.repository.MusicaRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class RelatorioService {

    private MusicaRepository musicaRepository;

    public RelatorioService(MusicaRepository musicaRepository) {
        this.musicaRepository = musicaRepository;
    }

    public List<MusicaTopDTO> topMusicas() {
        List<Musica> todas = musicaRepository.findByAtivoTrueOrderByTotalReproducoesDesc();

        List<MusicaTopDTO> resultado = new ArrayList<>();
        int limite = Math.min(10, todas.size());

        for (int i = 0; i < limite; i++) {
            Musica musica = todas.get(i);
            resultado.add(new MusicaTopDTO(
                    musica.getTitulo(),
                    musica.getArtista().getNome(),
                    musica.getTotalReproducoes()
            ));
        }

        return resultado;
    }
}
