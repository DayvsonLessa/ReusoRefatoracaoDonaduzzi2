package br.com.nogueiranogueira.aularefatoracao.solidproject.service;

import br.com.nogueiranogueira.aularefatoracao.solidproject.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UsuarioMailSenderService {

    private final SmtpEmailService smtpEmailService;

    // Injeção de dependência via construtor
    public UsuarioMailSenderService(SmtpEmailService smtpEmailService) {
        this.smtpEmailService = smtpEmailService;
    }

    public void enviarEmailBoasVindas(String email, String nome) {
        String assunto = "Bem-vindo, " + nome + "!";
        String mensagem = "Olá! Seu cadastro foi realizado com sucesso.";
        smtpEmailService.sendEmail(email, assunto, mensagem);
    }
}