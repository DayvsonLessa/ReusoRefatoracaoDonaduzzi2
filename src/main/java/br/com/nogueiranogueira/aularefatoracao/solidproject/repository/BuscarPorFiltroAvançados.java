package br.com.nogueiranogueira.aularefatoracao.solidproject.repository;

import br.com.nogueiranogueira.aularefatoracao.solidproject.model.Usuario;

import java.util.List;

public interface BuscarPorFiltroAvançados {
    List<Usuario> buscarPorFiltroAvançados(String nome, String email, String tipoUsuario);
}
