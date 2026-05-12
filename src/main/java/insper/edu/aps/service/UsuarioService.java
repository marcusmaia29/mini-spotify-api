package insper.edu.aps.service;

import insper.edu.aps.model.TipoPlano;
import insper.edu.aps.model.Usuario;
import insper.edu.aps.repository.UsuarioRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class UsuarioService {

    private UsuarioRepository usuarioRepository;

    public UsuarioService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    public Usuario criar(Usuario usuario) {
        usuario.setAtivo(true);
        usuario.setTipoPlano(TipoPlano.FREE);
        usuario.setDataCriacao(LocalDateTime.now());
        return usuarioRepository.save(usuario);
    }

    public Usuario get(Long id) {
        return usuarioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado"));
    }

    public List<Usuario> getAll() {
        return usuarioRepository.findByAtivoTrue();
    }

    public Usuario atualizar(Long id, Usuario usuario) {
        Usuario existe = get(id);
        existe.setNome(usuario.getNome());
        existe.setEmail(usuario.getEmail());
        if (usuario.getTipoPlano() != null) {
            existe.setTipoPlano(usuario.getTipoPlano());
        }
        return usuarioRepository.save(existe);
    }

    public void deletar(Long id) {
        Usuario existe = get(id);
        existe.setAtivo(false);
        usuarioRepository.save(existe);
    }
}
