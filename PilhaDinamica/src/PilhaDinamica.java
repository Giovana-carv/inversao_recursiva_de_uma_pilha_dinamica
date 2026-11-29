
public class PilhaDinamica {

    private CelulaPilha top;   // referência p o topo da pilha

    public PilhaDinamica() {
        this.top = null;       // pilha começa vazia
    }

    // Operações básicas

    public boolean isEmpyt() {
        return this.top == null;
    }

    public void push(int valor) {
        CelulaPilha novaCelula = new CelulaPilha();
        novaCelula.setDado(valor);
        novaCelula.setAnterior(this.top);
        this.top = novaCelula;
    }

    public int pop() {
        if (isEmpyt()) {
            System.out.println("Pilha Vazia!!! Nao ha o que desempilhar.");
            return -1;   // valor sentinela; 
        }
        int valor = this.top.getDado();
        this.top = this.top.getAnterior();
        return valor;
    }

    public int topo() {
        if (isEmpyt()) {
            System.out.println("Pilha Vazia!!! Nao ha topo.");
            return -1;
        }
        return this.top.getDado();
    }

    public void exibir() {
        if (isEmpyt()) {
            System.out.println("Pilha Vazia!!!");
            return;
        }
        CelulaPilha atual = this.top;
        System.out.print("Topo -> ");
        while (atual != null) {
            System.out.print(atual.getDado());
            if (atual.getAnterior() != null) {
                System.out.print(" -> ");
            }
            atual = atual.getAnterior();
        }
        System.out.println(" <- Base");
    }

    public void liberar() {
        
        while (!isEmpyt()) {
            this.top = this.top.getAnterior();
        }
        System.out.println("Pilha liberada (referencias removidas).");
    }

    // Inversão recursiva
    // Insere um valor na BASE da pila, usando apenas operações básicas
    private void inserirNaBase(int valor) {
        if (isEmpyt()) {
            push(valor);                 // caso base: pilha vazia, empilha
        } else {
            int temp = pop();            // remove o topo
            inserirNaBase(valor);        // recursão: desce até a base
            push(temp);                  // devolve o que foi removido
        }
    }

    // Inverte a pilha recursivamente
    public void inverter() {
        if (!isEmpyt()) {
            int temp = pop();            // remove o topo
            inverter();                  // inverte o resto
            inserirNaBase(temp);         // coloca o antigo topo na base
        }
    }
}