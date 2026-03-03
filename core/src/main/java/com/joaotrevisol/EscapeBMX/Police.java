package com.joaotrevisol.EscapeBMX;
import java.awt.image.BufferedImage;

public class Police extends GameObject {
    /*
     * Velocidade horizontal.
     * private porque é controle interno da Police.
     */
    private float speed = 2;

    public Police(float x, float y, BufferedImage sprite) {
        super(x, y, sprite);
    }

    @Override
    public void update() {

        // Move para direita (ou esquerda dependendo do seu jogo)
        x += speed;
    }
}
