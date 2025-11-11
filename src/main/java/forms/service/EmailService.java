package forms.service;

import forms.model.Contato;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {
    private final JavaMailSender mailSender;

    public EmailService(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    @Value("${spring.mail.username}")
    private String remetente;

    @Value("${app.mail.to}")
    private String destinatario;



    public void enviarEmailContato(Contato contato){
        SimpleMailMessage mensagem = new SimpleMailMessage();
        mensagem.setFrom(remetente);
        mensagem.setTo(destinatario);
        mensagem.setSubject("Novo contato via formulario");
        mensagem.setText("""
                Nome: %s
                Tipo de projeto: %s
                Whatsapp: %s
                Mensagem: %s
                """.formatted(
                        contato.getNome(),
                contato.getTipoProjeto(),
                contato.getWhatsapp(),
                contato.getMensagem()
        ));
        mailSender.send(mensagem);
    }
}
