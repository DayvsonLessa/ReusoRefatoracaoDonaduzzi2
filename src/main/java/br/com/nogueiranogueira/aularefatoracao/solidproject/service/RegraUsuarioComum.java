package br.com.nogueiranogueira.aularefatoracao.solidproject.service;

import br.com.nogueiranogueira.aularefatoracao.solidproject.dto.UsuarioDTO;
import br.com.nogueiranogueira.aularefatoracao.solidproject.model.Usuario;
import org.springframework.stereotype.Component;

@Component ("COMUM")
public class RegraUsuarioComum implements RegraUsuario {

    @Override
    public boolean seAplica(String tipo) {
        return "COMUM".equalsIgnoreCase(tipo);
    }

    @Override
    public Usuario criar(UsuarioDTO dto) {
        Usuario usuario = new Usuario(dto.nome(), dto.email(), dto.tipo());
        usuario.setPontos(0); // Regra: Comum começa com 0 pontos
        return usuario;
    }
}