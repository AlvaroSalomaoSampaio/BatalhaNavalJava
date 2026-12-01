import java.util.Random;
import java.util.Scanner;
public class App {
    //LISTA DO QUE FAZER:
    //1- ARRAY COM ESPAÇOS JÁ ATACADOS
    //2- MOSTRAR MAR DO INIMIGO (SEM A RESPOSTA, APENAS COM O QUE VC ATIROU)
    public static void main(String[] args) throws Exception {
        @SuppressWarnings("resource")
        Scanner Entrada = new Scanner(System.in);
        String[][] expressoesNarrador = {
            {"Incrível!","Desastroso!"},
            {"Ótimo!","Ah não!"},
            {"Perfeito!","Uhhh!"},
        };
        Random aleatorio = new Random();
        int falaAleatoria;
        System.out.println("Hora de jogar batalha naval");
        System.out.println("Quantos barcos cada jogador vai ter? ");
        final int qtdBArcos = Entrada.nextInt();
        int barcosInimigosRestante = qtdBArcos;
        int barcosRestante = qtdBArcos;
        int chuteX;
        int chuteY;
        String[][] marChutes = new String[4][4];
        String[][] meuMar = new String[4][4];
        String[][] marBot = new String[4][4];
        for (int x = 0; x<4;x++) {
            for (int y = 0; y<4;y++) {
                meuMar[x][y] = " ";
                marBot[x][y] = " ";
                marChutes[x][y] = " ";
            }
        }

        for (int i = 0; i<qtdBArcos; i++) {
            int x = aleatorio.nextInt(4);
            int y = aleatorio.nextInt(4);
            while (!marBot[x][y].equals(" ")) {
                x = aleatorio.nextInt(4);
                y = aleatorio.nextInt(4);
            }
            marBot[x][y] = "-";
        }
        for (int i = 0; i<qtdBArcos; i++) {
            int x = aleatorio.nextInt(4);
            int y = aleatorio.nextInt(4);
            while (!meuMar[x][y].equals(" ")) {
                x = aleatorio.nextInt(4);
                y = aleatorio.nextInt(4);
            }
            meuMar[x][y] = "-";
        }
        // imprime nosso mar
        System.out.println("Aqui está o seu mar: \n");
        imprimeMar(meuMar);
        int quemComeca = aleatorio.nextInt(2);
        if (quemComeca==1) { //player começa
            System.out.println("Você começa atacando!");
            while (barcosInimigosRestante>0 && barcosRestante>0) {
                // Seu ataque
                System.out.println("Hora de atacar o mar do inimigo! Quais as coordenadas do seu ataque?");
                imprimeMar(marChutes);
                System.out.println("Coordenada X: ");
                chuteX = Entrada.nextInt();
                System.out.println("Coordenada Y: ");
                chuteY = Entrada.nextInt();
                if (!marChutes[chuteX-1][chuteY-1].equals(" ")) {
                    System.out.println("Você já atacou esse lugar e desperdiçou um tiro.");
                } else if (marBot[chuteX-1][chuteY-1].equals(" ")) {
                    falaAleatoria = aleatorio.nextInt(3);
                    System.out.println(expressoesNarrador[falaAleatoria][1]+" Você errou. "+barcosInimigosRestante+" barcos inimigos restantes.");
                    marChutes[chuteX-1][chuteY-1] = "X";
                } else {
                    falaAleatoria = aleatorio.nextInt(3);
                    barcosInimigosRestante--;
                    System.out.println(expressoesNarrador[falaAleatoria][0]+" Você acertou. "+barcosInimigosRestante+" barcos inimigos restantes.");
                    marChutes[chuteX-1][chuteY-1] = "-";
                }
                if (barcosInimigosRestante==0) {
                    System.out.println("Você ganhou!");
                    break;
                }
                System.out.println("Vez do oponente.");
                // Ataque do oponente (Bot)
                int x = aleatorio.nextInt(4);
                int y = aleatorio.nextInt(4);
                System.out.println("O oponente ataca as coordenadas X="+(x+1)+", Y="+(y+1));
                System.out.println("Aqui está o seu mar: \n");
                imprimeMar(meuMar);
                if (meuMar[x][y].equals(" ")) {
                    falaAleatoria = aleatorio.nextInt(3);
                    System.out.println(expressoesNarrador[falaAleatoria][0]+" Ele errou. "+barcosRestante+" barcos restantes.");
                } else {
                    falaAleatoria = aleatorio.nextInt(3);
                    barcosRestante--;
                    System.out.println(expressoesNarrador[falaAleatoria][1]+" Ele acertou. "+barcosRestante+" barcos restantes.");
                }
                if (barcosRestante==0) {
                    System.out.println("O oponente ganhou!");
                    break;
                }
                System.out.println("Sua vez");
            }
        } else { // Bot começa atacando
            System.out.println("O oponente começa atacando!");
            while (barcosInimigosRestante>0 && barcosRestante>0) {
                // Ataque do oponente (Bot)
                int x = aleatorio.nextInt(4);
                int y = aleatorio.nextInt(4);
                System.out.println("O oponente ataca as coordenadas X="+(x+1)+", Y="+(y+1));
                imprimeMar(meuMar);
                if (meuMar[x][y].equals(" ")) {
                    falaAleatoria = aleatorio.nextInt(3);
                    System.out.println(expressoesNarrador[falaAleatoria][0]+" Ele errou. "+barcosRestante+" barcos restantes.");
                } else {
                    falaAleatoria = aleatorio.nextInt(3);
                    barcosRestante--;
                    System.out.println(expressoesNarrador[falaAleatoria][1]+" Ele acertou. "+barcosRestante+" barcos restantes.");
                }
                if (barcosRestante==0) {
                    System.out.println("O oponente ganhou!");
                    break;
                }
                // Seu ataque
                System.out.println("Hora de atacar o mar do inimigo! Quais as coordenadas do seu ataque?");
                imprimeMar(marChutes);
                System.out.println("Coordenada X: ");
                chuteX = Entrada.nextInt();
                System.out.println("Coordenada Y: ");
                chuteY = Entrada.nextInt();
                if (!marChutes[chuteX-1][chuteY-1].equals(" ")) {
                    System.out.println("Você já atacou esse lugar e desperdiçou um tiro.");
                } else if (marBot[chuteX-1][chuteY-1].equals(" ")) {
                    falaAleatoria = aleatorio.nextInt(3);
                    System.out.println(expressoesNarrador[falaAleatoria][1]+" Você errou. "+barcosInimigosRestante+" barcos inimigos restantes.");
                    marChutes[chuteX-1][chuteY-1] = "X";
                } else {
                    falaAleatoria = aleatorio.nextInt(3);
                    barcosInimigosRestante--;
                    System.out.println(expressoesNarrador[falaAleatoria][0]+" Você acertou. "+barcosInimigosRestante+" barcos inimigos restantes.");
                    marChutes[chuteX-1][chuteY-1] = "-";
                }
                if (barcosInimigosRestante==0) {
                    System.out.println("Você ganhou!");
                    break;
                }
                System.out.println("Vez do oponente.");
            }
        }
    }
 
    // Imprime qualquer mar usando SEMPRE mar[x][y]:
    // linhas = Y, colunas = X
    static void imprimeMar(String[][] mar) {
        System.out.println("    1X   2X   3X   4X");
        for (int y = 0; y<4; y++) {
            System.out.print((y+1)+"Y");
            for (int x = 0; x<4; x++) {
                System.out.print(" |"+mar[x][y]+"| ");
            }
            System.out.println("\n");
        }
    }
}