package EstruturaDEDados.Pilha;

public class PilhaSimples {
    String[] pilha;

    public void inicializaPilha(int tamanho) {
        this.pilha = new String[tamanho];
        System.out.println("Pilha criada");
    }

    public boolean estaCheia() {
        if (this.pilha[(pilha.length-1)] != null) {
            return false;
        } else {
            return true;
        }
    }

    public boolean estaVazia() {
        if (this.pilha[0] == null) {
            return true;
        } else {
            return false;
        }
    }

    public void empilhar(String elemento) {
        if (estaCheia()) {
            System.out.println("Não há espaço dentro da Pilha, ela está cheia");
        } else {
            for (int i = 0; i<this.pilha.length; i++) {
                if (this.pilha[i] == null) {
                    this.pilha[i] = elemento;
                    break;
                }
            }
        }
    }

    public void desempilhar() {
        if (estaVazia()) {
            System.out.println("Não há elementos a serem retirados da Pilha, ela está vazia");
        } else {
            for (int i = 0; (i+1)<this.pilha.length-1; i++) {
                if (this.pilha[i] != null && this.pilha[i+1] == null ) {
                    this.pilha[i] = null;
                    System.out.println("Elemento retirado");
                }
            }
        }
    }

}
