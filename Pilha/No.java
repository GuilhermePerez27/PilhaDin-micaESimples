package EstruturaDEDados.Pilha;

public class No {
    String conteudo;
    No proximo;

    public No(String conteudo) {
        this.conteudo = conteudo;
        this.proximo = null;
    }

    public String getConteudo() {
        return this.conteudo;
    }

    public void setConteudo(String conteudo) {
        this.conteudo = conteudo;
    }

    public No getProximo() {
        return proximo;
    }

    public void setProximo(No proximo) {
        this.proximo = proximo;
    }
}

