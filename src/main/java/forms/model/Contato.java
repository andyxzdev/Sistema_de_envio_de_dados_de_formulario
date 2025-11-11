package forms.model;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class Contato {

    // NotBlank serve pra dizer que esse campo é obrigatório
    @NotBlank
    private String nome;

   @NotBlank
    private String tipoProjeto;

    private String whatsapp;

    @NotBlank
    private String mensagem;

    public @NotBlank String getNome() {
        return nome;
    }

    public void setNome(@NotBlank String nome) {
        this.nome = nome;
    }

    public @NotBlank String getTipoProjeto() {
        return tipoProjeto;
    }

    public void setTipoProjeto(@NotBlank String tipoProjeto) {
        this.tipoProjeto = tipoProjeto;
    }

    public String getWhatsapp() {
        return whatsapp;
    }

    public void setWhatsapp(String whatsapp) {
        this.whatsapp = whatsapp;
    }

    public @NotBlank String getMensagem() {
        return mensagem;
    }

    public void setMensagem(@NotBlank String mensagem) {
        this.mensagem = mensagem;
    }
}
