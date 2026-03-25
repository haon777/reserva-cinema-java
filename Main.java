import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        // Matriz 5x5 (25 lugares no total)
        String[][] mapa = new String[5][5];

        // Inicializar o mapa (vazio = [L])
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                mapa[i][j] = "[L]"; // L de Livre
            }
        }

        int opcao = 0;
        while (opcao != 3) {
            System.out.println("\n--- CINE SOROCABA - RESERVA DE ASSENTOS ---");
            System.out.println("1 - Ver Mapa de Assentos");
            System.out.println("2 - Reservar Poltrona");
            System.out.println("3 - Sair");
            System.out.print("Escolha: ");
            opcao = leitor.nextInt();

            if (opcao == 1) {
                System.out.println("\n      TELA DO CINEMA      ");
                System.out.println("   0   1   2   3   4"); // Índices das colunas
                for (int i = 0; i < 5; i++) {
                    System.out.print(i + " "); // Índice da linha
                    for (int j = 0; j < 5; j++) {
                        System.out.print(mapa[i][j] + " ");
                    }
                    System.out.println();
                }

            } else if (opcao == 2) {
                System.out.print("Digite a Fila (0-4): ");
                int fila = leitor.nextInt();
                System.out.print("Digite a Cadeira (0-4): ");
                int cadeira = leitor.nextInt();

                if (fila >= 0 && fila < 5 && cadeira >= 0 && cadeira < 5) {
                    if (mapa[fila][cadeira].equals("[L]")) {
                        mapa[fila][cadeira] = "[X]"; // X de Ocupado
                        System.out.println(">>> Reserva confirmada na Fila " + fila + ", Cadeira " + cadeira + "!");
                    } else {
                        System.out.println(">>> Erro: Esse assento ja esta ocupado!");
                    }
                } else {
                    System.out.println(">>> Erro: Posicao inexistente!");
                }
            }
        }
        System.out.println("Saindo do sistema de reserva...");
    }
}