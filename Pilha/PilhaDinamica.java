package EstruturaDEDados.Pilha;

public class PilhaDinamica {
    No head;

    public void empilhar(String elemento) {
        if (pilhaVazia()) {
            this.head.setConteudo(elemento);
        } else {
            No aux = this.head;
            No novoNo = new No(elemento);
            while (aux.getProximo() != null) {
                aux = aux.getProximo();
            }
            aux.setProximo(novoNo);
        }
    }

    public void desempilhar() {
        if (pilhaVazia()) {
            System.out.println("Não há elementos a serem retirados da Pila");
        } else {
            No aux = this.head;
            while (aux.getProximo() != null) {
                aux = aux.getProximo();
            }
            aux.setConteudo(null);
        }

    }

    public void inicializaPilha() {
        this.head = new No(null);
        System.out.println("Pilha criada");
    }

    public boolean pilhaVazia() {
        if (this.head == null) {
            return true;
        } else {
            return false;
        }
    }
}
