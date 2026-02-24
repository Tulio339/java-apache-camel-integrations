package br.com.meu_primeiro_camel;

public class MensagemJson {

    private String mensagem;

    public MensagemJson() {
    }

    public MensagemJson(String mensagem) {
        this.mensagem = mensagem;
    }


    public String getMensagem() {
        return mensagem;
    }

    public void setMensagem(String mensagem) {
        this.mensagem = mensagem;
    }
}


