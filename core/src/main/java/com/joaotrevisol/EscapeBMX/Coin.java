package com.joaotrevisol.EscapeBMX;
import java.awt.image.BufferedImage;

public class Coin extends GameObject {

    private float speed = 3;

    public Coin(float x, float y, BufferedImage sprite) {
        super(x, y, sprite);
    }

    @Override
    public void update() {
        // Move junto com o cenário
        x -= speed;
    }
}
