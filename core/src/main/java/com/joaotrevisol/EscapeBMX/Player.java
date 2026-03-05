package com.joaotrevisol.EscapeBMX;
import java.awt.Graphics;
import java.awt.image.BufferedImage;
import javax.imageio.ImageIO;
import java.io.IOException;

public class Player {

    // =====================================================
    // ENUM DE ESTADOS
    // =====================================================
    // Usamos enum para evitar erros de digitação
    // e deixar o código mais seguro e organizado.
    private enum State {
        IDLE,       // Parado
        PEDALING,   // Andando
        JUMPING,    // No ar (subindo ou descendo)
        CRASHED     // Caiu da bike (Game Over)
    }

    // Estado inicial do jogador
    private State currentState = State.IDLE;

    // =====================================================
    // POSIÇÃO E FÍSICA
    // =====================================================
    private float x;
    private float y;

    private float velY = 0;        // Velocidade vertical
    private float gravity = 0.5f;  // Força da gravidade
    private boolean onGround = true; // Controla se está no chão


    // =====================================================
    // INPUT (FLAGS CONTROLADAS PELO TECLADO)
    // =====================================================
    // Usamos boolean ao invés de mover direto no teclado
    // Isso deixa a lógica centralizada no update()
    private boolean movingRight = false;


    // =====================================================
    // SPRITES
    // =====================================================
    private BufferedImage idleSprite;

    private BufferedImage[] pedalFrames;
    private BufferedImage[] jumpFrames;
    private BufferedImage[] crashFrames;

    // Sprite atual que será desenhado
    private BufferedImage currentSprite;


    // =====================================================
    // CONTROLE DE ANIMAÇÃO
    // =====================================================
    private int animationCounter = 0;  // Controla o tempo
    private int currentFrame = 0;      // Índice do frame atual
    private int animationSpeed = 8;    // Quanto menor, mais rápido


    // =====================================================
    // CONTROLE DE GAME OVER
    // =====================================================
    private boolean crashAnimationFinished = false;


    // =====================================================
    // CONSTRUTOR
    // =====================================================
    public Player(float x, float y) {
        this.x = x;
        this.y = y;

        loadSprites();
    }


    // =====================================================
    // CARREGAMENTO DE IMAGENS (executa apenas 1 vez)
    // =====================================================
    private void loadSprites() {
        try {

            // Sprite parado
            idleSprite = ImageIO.read(
                getClass().getResource("/assets/player_idle.png")
            );

            // Arrays de animação
            pedalFrames = new BufferedImage[10];
            jumpFrames = new BufferedImage[10];
            crashFrames = new BufferedImage[10];

            // Carrega animação de pedalar
            for (int i = 0; i < 10; i++) {
                pedalFrames[i] = ImageIO.read(
                    getClass().getResource("/assets/pedal_" + (i+1) + ".png")
                );
            }

            // Carrega animação de pulo
            for (int i = 0; i < 10; i++) {
                jumpFrames[i] = ImageIO.read(
                    getClass().getResource("/assets/jump_" + (i+1) + ".png")
                );
            }

            // Carrega animação de queda da bike
            for (int i = 0; i < 10; i++) {
                crashFrames[i] = ImageIO.read(
                    getClass().getResource("/assets/crash_" + (i+1) + ".png")
                );
            }

            // Começa parado
            currentSprite = idleSprite;

        } catch (IOException e) {
            e.printStackTrace();
        }
    }


    // =====================================================
    // UPDATE (CÉREBRO DO PERSONAGEM)
    // =====================================================
    public void update() {

        // -------------------------------------------------
        // Se ele caiu da bike, só roda animação de crash
        // -------------------------------------------------
        if (currentState == State.CRASHED) {
            animateCrash();
            return; // BLOQUEIA qualquer outra lógica
        }

        // -------------------------------------------------
        // Movimento horizontal
        // -------------------------------------------------
        if (movingRight) {
            x += 3; // velocidade horizontal
        }

        // -------------------------------------------------
        // Gravidade
        // -------------------------------------------------
        velY += gravity;
        y += velY;

        // -------------------------------------------------
        // Simulação simples de chão
        // -------------------------------------------------
        if (y >= 300) { // 300 representa o chão
            y = 300;
            velY = 0;
            onGround = true;
        } else {
            onGround = false;
        }


        // =================================================
        // DEFINIÇÃO DE ESTADO (ORDEM IMPORTA)
        // =================================================

        // Estados no ar têm prioridade
        if (!onGround) {
            setState(State.JUMPING);
        }
        else {
            if (movingRight) {
                setState(State.PEDALING);
            } else {
                setState(State.IDLE);
            }
        }


        // =================================================
        // ATUALIZA ANIMAÇÃO CONFORME ESTADO
        // =================================================

        switch (currentState) {

            case IDLE:
                currentSprite = idleSprite;
                break;

            case PEDALING:
                animateLoop(pedalFrames);
                break;

            case JUMPING:
                animateLoop(jumpFrames);
                break;

            default:
                break;
        }
    }


    // =====================================================
    // ANIMAÇÃO NORMAL (LOOP)
    // =====================================================
    private void animateLoop(BufferedImage[] frames) {

        animationCounter++;

        if (animationCounter >= animationSpeed) {

            currentFrame++;

            // Loop infinito
            if (currentFrame >= frames.length) {
                currentFrame = 0;
            }

            currentSprite = frames[currentFrame];

            animationCounter = 0;
        }
    }


    // =====================================================
    // ANIMAÇÃO DE CRASH (SEM LOOP)
    // =====================================================
    private void animateCrash() {

        animationCounter++;

        if (animationCounter >= animationSpeed) {

            currentFrame++;

            if (currentFrame >= crashFrames.length) {

                // Trava no último frame
                currentFrame = crashFrames.length - 1;

                crashAnimationFinished = true;
            }

            currentSprite = crashFrames[currentFrame];

            animationCounter = 0;
        }
    }


    // =====================================================
    // RENDER (APENAS DESENHA)
    // =====================================================
    public void render(Graphics g) {
        g.drawImage(currentSprite, (int)x, (int)y, null);
    }


    // =====================================================
    // TROCA DE ESTADO
    // =====================================================
    private void setState(State newState) {

        if (this.currentState != newState) {

            // Reset da animação ao trocar estado
            currentFrame = 0;
            animationCounter = 0;
        }

        this.currentState = newState;
    }


    // =====================================================
    // INPUT (CHAMADO PELO KEYLISTENER)
    // =====================================================
    public void setMovingRight(boolean value) {
        this.movingRight = value;
    }

    public void jump() {
        if (onGround) {
            velY = -10; // força do pulo
            onGround = false;
        }
    }


    // =====================================================
    // CHAMAR QUANDO BATER EM OBSTÁCULO
    // =====================================================
    public void crash() {
        setState(State.CRASHED);

        currentFrame = 0;
        animationCounter = 0;

        crashAnimationFinished = false;
    }


    // =====================================================
    // USADO PARA MOSTRAR GAME OVER
    // =====================================================
    public boolean isCrashAnimationFinished() {
        return crashAnimationFinished;
    }
}
