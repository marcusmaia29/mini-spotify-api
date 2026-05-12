package insper.edu.aps.controller;

import insper.edu.aps.dto.MusicaTopDTO;
import insper.edu.aps.service.RelatorioService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/relatorios")
public class RelatorioController {

    private RelatorioService relatorioService;

    public RelatorioController(RelatorioService relatorioService) {
        this.relatorioService = relatorioService;
    }

    // retorna top 10 músicas mais reproduzidas
    @GetMapping("/top-musicas")
    public ResponseEntity<List<MusicaTopDTO>> topMusicas() {
        return ResponseEntity.ok(relatorioService.topMusicas());
    }
}
