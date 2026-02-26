package br.com.nogueiranogueira.aularefatoracao.solidproject.service;

import br.com.nogueiranogueira.aularefatoracao.solidproject.dto.UsuarioDTO;
import br.com.nogueiranogueira.aularefatoracao.solidproject.model.Usuario;
import br.com.nogueiranogueira.aularefatoracao.solidproject.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class GerenciadorUsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final Map<String, RegraUsuario> regrasUsuario;

    @Autowired
    public GerenciadorUsuarioService(UsuarioRepository usuarioRepository,
                                     Map<String, RegraUsuario> regrasUsuario) {
        this.usuarioRepository = usuarioRepository;
        this.regrasUsuario = regrasUsuario;
    }

    public Usuario criarUsuario(UsuarioDTO dto) {
        validarEmail(dto.email());

        RegraUsuario regra = regrasUsuario.get(dto.tipo().toUpperCase());
        if (regra == null) {
            throw new IllegalArgumentException("Tipo inválido: " + dto.tipo());
        }

        if ("VIP".equalsIgnoreCase(dto.tipo())) {
            validarIdade(dto.idade());
        }

        Usuario usuario = regra.criar(dto);
        return usuarioRepository.save(usuario);
    }

    private void validarEmail(String email) {
        if (email == null || !email.contains("@")) {
            throw new IllegalArgumentException("E-mail inválido");
        }
    }

    private void validarIdade(int idade) {
        if (idade < 18) {
            throw new IllegalArgumentException("Usuário deve ser maior de idade");
        }
    }

}