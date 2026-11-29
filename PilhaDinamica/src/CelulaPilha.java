
public class CelulaPilha {

    private int dado;              // valor inteiro armazenado
    private CelulaPilha anterior;  // referência para o nó de baixo

    // Construtor sem parâmetros
    public CelulaPilha() {
        this.dado = 0;
        this.anterior = null;
    }

    // Construtor com parâmetros
    public CelulaPilha(int dado, CelulaPilha anterior) {
        this.dado = dado;
        this.anterior = anterior;
    }

    public int getDado() {
        return this.dado;
    }

    public void setDado(int dado) {
        this.dado = dado;
    }

    public CelulaPilha getAnterior() {
        return this.anterior;
    }

    public void setAnterior(CelulaPilha anterior) {
        this.anterior = anterior;
    }
}