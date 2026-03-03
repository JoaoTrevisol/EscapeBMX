package com.joaotrevisol.EscapeBMX;

import java.awt.Graphics;
import java.awt.image.BufferedImage;

/*
 * Classe base para TODOS os objetos do jogo.
 * Player, Police, Obstacle e Coin vão herdar dela.
 */
public abstract class GameObject {
    // Posição do objeto na tela
    protected float x;
    protected float y;

    // Imagem que será desenhada
    protected BufferedImage sprite;

    // Construtor base
    public GameObject(float x, float y, BufferedImage sprite) {
        this.x = x;
        this.y = y;
        this.sprite = sprite;
    }

    /*
     * Método update()
     * Cada classe filha será OBRIGADA a implementar
     * Aqui vai a lógica de movimento e comportamento.
     */
    public abstract void update();

    /*
     * Método render()
     * Responsável por desenhar o objeto na tela.
     */
    public void render(Graphics g) {
        g.drawImage(sprite, (int) x, (int) y, null);
    }

    // Getters básicos
    public float getX() { return x; }
    public float getY() { return y; }
}
