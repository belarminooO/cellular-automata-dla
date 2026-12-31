package GameOfLife;

import Pro.IProcessingApp;
import processing.core.PApplet;

public class Testeca implements IProcessingApp {

    private static final float INTERVALO = 0.1f; // segundos entre geracoes

    private int nrows = 50;
    private int ncols = 50;
    private CellularAutomata ca;
    private boolean paused = false;
    private float time = 0;

    @Override
    public void setup(PApplet p) {
        ca = new CellularAutomata(p, nrows, ncols);
        ca.initRandom();
    }

    @Override
    public void draw(PApplet p, float dt) {
        ca.display(p);
        time += dt;

        if (!paused && time >= INTERVALO) {
            ca.update();
            time = 0;
        }
    }

    // Clicar numa celula muda o seu estado
    @Override
    public void mousePressed(PApplet p) {
        ca.toggle(p.mouseX, p.mouseY);
    }

    // Espaco: pausa | N: avanca uma geracao | R: estado aleatorio | F: le teste.txt | C: limpa
    @Override
    public void keyPressed(PApplet p) {
        switch (Character.toLowerCase(p.key)) {
            case ' ' -> paused = !paused;
            case 'n' -> ca.update();
            case 'r' -> ca.initRandom();
            case 'f' -> ca.initFromFile("GameOfLife/teste.txt");
            case 'c' -> ca.clear();
        }
    }
}
