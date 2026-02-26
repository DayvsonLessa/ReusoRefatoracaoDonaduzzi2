package br.com.nogueiranogueira.aularefatoracao.solidproject.service;

import br.com.nogueiranogueira.aularefatoracao.solidproject.dto.UsuarioDTO;
import br.com.nogueiranogueira.aularefatoracao.solidproject.model.Usuario;

public interface RegraUsuario {
    // Verifica se a regra é para o tipo (COMUM, VIP, etc)
    boolean seAplica(String tipo);

    // Contém a lógica de criação específica
    Usuario criar(UsuarioDTO dto);
}