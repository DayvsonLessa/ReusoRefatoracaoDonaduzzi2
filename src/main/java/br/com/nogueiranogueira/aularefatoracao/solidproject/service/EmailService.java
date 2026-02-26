package br.com.nogueiranogueira.aularefatoracao.solidproject.service;

import br.com.nogueiranogueira.aularefatoracao.solidproject.model.Usuario;

public interface EmailService {
    void sendEmail(String to, String subject, String body);

}
