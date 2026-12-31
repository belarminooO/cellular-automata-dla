import DLA.DLA;
import DLA.Walker;
import GameOfLife.CellularAutomata;
import processing.awt.PGraphicsJava2D;
import processing.core.PApplet;

/**
 * Testes das simulacoes sem abrir a janela. Termina com erro se algum falhar.
 */
public class SimulacoesTest {

    public static void main(String[] args) {
        PApplet p = new PApplet();
        PGraphicsJava2D g = new PGraphicsJava2D();
        p.width = 800;
        p.height = 600;
        g.setParent(p);
        g.setPrimary(false);
        g.setSize(800, 600);
        p.g = g;
        g.beginDraw();

        gameOfLife(p);
        dla(p);
        System.out.println("Todos os testes passaram");
        System.exit(0); // O sintetizador MIDI mantem o programa aberto
    }

    private static void gameOfLife(PApplet p) {
        CellularAutomata ca = new CellularAutomata(p, 50, 50);
        int w = ca.getCellWidth();
        int h = ca.getCellHeight();

        // Um blinker alterna entre horizontal e vertical
        for (int col = 10; col <= 12; col++) {
            ca.toggle(col * w, 10 * h);
        }
        verificar(ca.countAlive() == 3, "blinker inicial");
        ca.update();
        verificar(ca.countAlive() == 3 && ca.getCell(9, 11).getState() == 1 && ca.getCell(11, 11).getState() == 1, "blinker vertical");
        ca.update();
        verificar(ca.getCell(10, 10).getState() == 1 && ca.getCell(10, 12).getState() == 1, "blinker horizontal");

        // Nascimento com 6 vizinhos, a regra extra deste projeto
        ca.clear();
        for (int col = 20; col <= 22; col++) {
            ca.toggle(col * w, 20 * h);
            ca.toggle(col * w, 22 * h);
        }
        ca.update();
        verificar(ca.getCell(21, 21).getState() == 1, "nasce com 6 vizinhos");

        // A grelha e toroidal: um bloco no canto continua estavel
        ca.clear();
        ca.toggle(0, 0);
        ca.toggle(49 * w, 0);
        ca.toggle(0, 49 * h);
        ca.toggle(49 * w, 49 * h);
        ca.update();
        verificar(ca.countAlive() == 4, "vizinhanca toroidal");

        ca.initFromFile("GameOfLife/teste.txt");
        verificar(ca.countAlive() == 5, "le o ficheiro");
        ca.initFromFile("nao_existe.txt");
        verificar(ca.countAlive() == 5, "ficheiro em falta nao apaga o estado");
        ca.toggle(-50, 5000);
        verificar(ca.countAlive() == 5, "clique fora da grelha");
    }

    private static void dla(PApplet p) {
        p.randomSeed(7);
        DLA app = new DLA();
        app.setup(p);
        verificar(Walker.num_stopped == 1 && Walker.num_wanders == 200, "estado inicial");

        for (int i = 0; i < 1500; i++) {
            app.draw(p, 0.03f);
        }
        verificar(Walker.num_stopped > 1, "o agregado cresce");
        verificar(Walker.num_wanders == 200, "cada particula agregada e substituida");

        p.key = ' ';
        app.keyPressed(p);
        verificar(Walker.num_stopped == 1 && Walker.num_wanders == 200, "reiniciar limpa os contadores");
    }

    private static void verificar(boolean condicao, String nome) {
        if (!condicao) {
            throw new AssertionError(nome);
        }
        System.out.println("ok - " + nome);
    }
}
