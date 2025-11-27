import java.util.Scanner;
import java.util.Random;

public class main1 {

    private static Lutador criarLutador(Scanner scanner) {
        System.out.print("Nome do lutador: ");
        String nome = scanner.nextLine();

        int tipo = -1;
        while (tipo < 1 || tipo > 3) {
            System.out.println("Escolha o tipo (1: Leve, 2: Médio, 3: Pesado): ");
            if (scanner.hasNextInt()) {
                tipo = scanner.nextInt();
            } else {
                scanner.next(); // Limpa entrada inválida
                tipo = -1;
            }
        }
        scanner.nextLine(); // Consome o \n

        switch (tipo) {
            case 1:
                return new LutadorLeve(nome);
            case 2:
                return new LutadorMedio(nome);
            case 3:
                return new LutadorPesado(nome);
            default:
                return new LutadorMedio(nome); // Fallback
        }
    }

    public static void main(String[] args) {
        Scanner leia = new Scanner(System.in);
        Random random = new Random();

        Lutador[] lutadores = new Lutador[2];

        System.out.println("-Cadastro do Jogador:");
        lutadores[0] = criarLutador(leia);
        System.out.println("Cadastro do Oponente:");
        lutadores[1] = criarLutador(leia);
        Lutador jogador = lutadores[0];
        Lutador oponente = lutadores[1];


        System.out.println("INICIO DO COMBATE  ");
        jogador.mostrarStatus();
        oponente.mostrarStatus();
        int turno = 1;
        while (jogador.estaVivo() && oponente.estaVivo()) {
            System.out.println("--------- TURNO " + turno + " ---------------");
            int acao = -1;
            while (acao < 1 || acao > 3) {
                System.out.println("\n" + jogador.getNome() + ", escolha a ação:");
                System.out.println("1-Ataque normal");
                System.out.println("2-Golpe especial (Energia: " + jogador.getEnergia() + ")");
                System.out.println("3 -Defesa");
                System.out.print("Ação: ");
                if (leia.hasNextInt()) {
                    acao = leia.nextInt();
                } else {
                    leia.next();
                    acao = -1;
                }
                leia.nextLine();

                switch (acao) {
                    case 1:
                        jogador.atacar(oponente);
                        break;
                    case 2:
                        jogador.especial(oponente);
                        break;
                    case 3:
                        jogador.defender();
                        break;
                }
                if (!oponente.estaVivo()) break;
                if (oponente.estaVivo()) {
                    int acaoOponente = random.nextInt(3);

                    if (acaoOponente == 1 && oponente.getEnergia() < 30) {
                        acaoOponente = random.nextInt(2) == 0 ? 0 : 2;
                    }

                    System.out.println(" Ação do Oponente");
                    switch (acaoOponente) {
                        case 0:
                            oponente.atacar(jogador);
                            break;
                        case 1:
                            oponente.especial(jogador);
                            break;
                        case 2:
                            oponente.defender();
                            break;
                    }
                }
                if (!jogador.estaVivo()) break;
                System.out.println("Status atualizado ");
                jogador.mostrarStatus();
                oponente.mostrarStatus();
                turno++;
            }
            System.out.println("--------------------------------");
            if (jogador.estaVivo()) {
                System.out.println("O VENCEDOR É: " + jogador.getNome() + "!");
            } else if (oponente.estaVivo()) {
                System.out.println("O VENCEDOR  : " +  oponente.getNome() + "!");
            } else {
                System.out.println("EMPATE!");
            }
            System.out.println("**********************************");

            leia.close();

        }


    }
}