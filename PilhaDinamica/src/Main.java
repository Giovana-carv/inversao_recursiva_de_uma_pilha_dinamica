import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc = new Scanner(System.in);
        PilhaDinamica pilha = new PilhaDinamica();
        int opcao = -1;

        while (opcao != 6) {
            System.out.println("\n===== MENU =====");
            System.out.println("1 - Empilhar");
            System.out.println("2 - Desempilhar");
            System.out.println("3 - Consultar topo");
            System.out.println("4 - Exibir pilha");
            System.out.println("5 - Inverter pilha");
            System.out.println("6 - Encerrar");
            System.out.print("Escolha: ");
            opcao = sc.nextInt();

            switch (opcao) {
                case 1:
                    System.out.print("Valor a empilhar: ");
                    int v = sc.nextInt();
                    pilha.push(v);
                    System.out.println("Empilhado: " + v);
                    break;

                case 2:
                    if (pilha.isEmpyt()) {
                        System.out.println("Pilha Vazia!!! Nao ha o que desempilhar.");
                    } else {
                        int removido = pilha.pop();
                        System.out.println("Removido: " + removido);
                    }
                    break;

                case 3:
                    if (pilha.isEmpyt()) {
                        System.out.println("Pilha Vazia!!! Nao ha topo.");
                    } else {
                        System.out.println("Topo: " + pilha.topo());
                    }
                    break;

                case 4:
                    pilha.exibir();
                    break;

                case 5:
                    pilha.inverter();
                    System.out.println("Pilha invertida!");
                    pilha.exibir();
                    break;

                case 6:
                    pilha.liberar();
                    System.out.println("Encerrando...");
                    break;

                default:
                    System.out.println("Opcao invalida!");
            }
        }
        sc.close();
	}

}
