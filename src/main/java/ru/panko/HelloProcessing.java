package ru.panko;

import processing.core.PApplet;
import processing.core.PFont;

public class HelloProcessing extends PApplet{
    public static void main(String[] passedArgs) {
        String[] appletArgs = new String[] { "ru.panko.HelloProcessing" };
        PApplet.main(appletArgs);
    }

    @Override
    public void settings() {
        size(512, 512);
    }

    int fontSize = 16;

    @Override
    public void setup() {
        background(230, 230, 230);

        String[] fontList = PFont.list();
        printArray(fontList);

        PFont font = createFont("Roboto-Thin", fontSize);
        textFont(font);
    }

    @Override
    public void draw() {
        background(240, 240, 240);

        String pos = String.format("%d:%d", mouseX, mouseY);
        fill(0);
        text(pos, mouseX + 16, mouseY + fontSize);
        ellipse(mouseX, mouseY, 10, 10);
    }
}
