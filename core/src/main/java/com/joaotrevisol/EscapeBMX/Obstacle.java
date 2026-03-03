package com.joaotrevisol.EscapeBMX;

import java.awt.image.BufferedImage;

/*
 * Classe Obstacle
 * Obstáculos que vêm na direção do jogador.
 */
public class Obstacle extends GameObject {

    private float speed = 3;

    public Obstacle(float x, float y, BufferedImage sprite) {
        super(x, y, sprite);
    }

    @Override
    public void update() {

        // Move para esquerda
        x -= speed;
    }
}
