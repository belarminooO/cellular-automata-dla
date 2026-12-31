package Pro;

import DLA.DLA;
import GameOfLife.Testeca;
import processing.core.PApplet;

public class ProcessingSetup extends PApplet {
    private static IProcessingApp app;
    private int lastUpdateTime;

    @Override
    public void setup(){
        app.setup(this);
        lastUpdateTime = millis();
    }
    @Override
    public void draw(){
        int now = millis();
        float dt = (now - lastUpdateTime)/1000f;
        app.draw(this, dt);
        lastUpdateTime = now;
    }

    @Override
    public void mousePressed() {
        app.mousePressed(this);
    }

    @Override
    public void keyPressed() {
        app.keyPressed(this);
    }

    @Override
    public void settings(){
        size(800, 600);
    }

    public static void main(String[] args) {
        // "gol" abre o Game of Life. Sem argumentos abre o DLA
        if (args.length > 0 && args[0].equals("gol")) {
            app = new Testeca();
        } else {
            app = new DLA();
        }
        PApplet.main(ProcessingSetup.class);
    }

}

