package com.joaotrevisol.EscapeBMX;
import java.awt.image.BufferedImage;

class Player extends GameObject {
    /*
     * private porque:
     * - Só o próprio Player deve controlar sua velocidade.
     * - Nenhuma outra classe deve alterar diretamente isso.
     */
    private float velocityY;

    /*
     * Gravidade constante.
     * Também private porque é regra interna do Player.
     */
    private float gravity = 0.5f;

    /*
     * Construtor do Player.
     * Ele chama o construtor da classe pai (GameObject).
     */
    public Player(float x, float y, BufferedImage sprite) {
        super(x, y, sprite); // inicializa posição e sprite
    }

    /*
     * update() roda a cada frame.
     * Aqui colocamos o comportamento do Player.
     */
    @Override
    public void update() {

        // Aplica gravidade (aumenta a velocidade para baixo)
        velocityY += gravity;

        // Atualiza posição vertical
        y += velocityY;
    }

    /*
     * Método público porque o teclado (ou InputHandler)
     * precisará chamar ele.
     */
    public void jump() {
        velocityY = -10; // valor negativo faz subir
    }
}
