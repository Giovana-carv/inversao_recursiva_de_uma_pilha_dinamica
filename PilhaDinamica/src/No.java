
public class No {

    private int dado;              // valor inteiro armazenado
    private No anterior;  // referência para o nó de baixo

    // Construtor sem parâmetros
    public No() {
        this.dado = 0;
        this.anterior = null;
    }

    // Construtor com parâmetros
    public No(int dado, No anterior) {
        this.dado = dado;
        this.anterior = anterior;
    }

    public int getDado() {
        return this.dado;
    }

    public void setDado(int dado) {
        this.dado = dado;
    }

    public No getAnterior() {
        return this.anterior;
    }

    public void setAnterior(No anterior) {
        this.anterior = anterior;
    }
}