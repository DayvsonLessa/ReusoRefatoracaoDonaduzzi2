package br.com.nogueiranogueira.aularefatoracao.solidproject.service;

import br.com.nogueiranogueira.aularefatoracao.solidproject.dto.UsuarioDTO;
import br.com.nogueiranogueira.aularefatoracao.solidproject.model.Usuario;
import org.springframework.stereotype.Component;

@Component ("VIP")
public class RegraUsuarioVIP implements RegraUsuario {

    @Override
    public boolean seAplica(String tipo) {
        return "VIP".equalsIgnoreCase(tipo);
    }

    @Override
    public Usuario criar(UsuarioDTO dto) {
        // Validação de negócio específica para VIP
        if (dto.idade() < 18) {
            throw new IllegalArgumentException("Usuários VIP devem ser maiores de idade.");
        }

        Usuario usuario = new Usuario(dto.nome(), dto.email(), dto.tipo());
        usuario.setPontos(100); // Regra: VIP começa com 100 pontos
        return usuario;
    }
}




