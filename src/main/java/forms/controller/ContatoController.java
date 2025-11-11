package forms.controller;

import forms.model.Contato;
import forms.service.EmailService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

// aqui diz quem pode acessar meu backend,fazendo meu back conversar com o front
@CrossOrigin(origins = {"http://localhost:5173", "http://localhost:3000"})
@RestController
// aqui é a porta de entrada da rota da minha api, Todas as URLs dentro desta classe começam com ela
@RequestMapping("/api")
    public class ContatoController {

    private final EmailService emailService;

    public ContatoController(EmailService emailService){
        this.emailService = emailService;
    }

    @PostMapping("/contato")
    // o <?> faz a resposta devolver e receber qualquer tipo de dado
    public ResponseEntity<?> receberContato(@Valid @RequestBody Contato contato){
        // o Valid valida os dados do model/objeto Contato (nome,email,mensagem etc)
        // o nome contato depois de Contato serve para nao precisar se referir sempre ao objeto em si
        System.out.println("Contato recebido" + contato);

        // try e catch é o if e else da validação/tratamento de erro
        // o Exception e = é pegar qualquer erro e chamar de 'e'
        // o e é o objeto que vai ter as infos do erro, como um relatorio do que aconteceu
        // Stack trace traz detalhes do problema e printa no console e pro usuario, ele só printa o erro do body

        try {
            emailService.enviarEmailContato(contato);
            return ResponseEntity.ok("Mensagem enviada com sucesso");
        } catch (Exception e){
            e.printStackTrace();
            return ResponseEntity.internalServerError().body("Erro ao enviar Email");
        }
    }
}

