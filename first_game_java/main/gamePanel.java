package main;

import javax.swing.JPanel;
import entity.Player;
import object.SuperObject;
import tile.TileManager;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;

public class gamePanel extends JPanel implements Runnable {

    // PARAMÈTRES DE L'ÉCRAN
    final int originalTileSize = 16;
    final int scale = 3;
    public final int tileSize = originalTileSize * scale; // 48x48
    public final int maxScreenCol = 16;
    public final int maxScreenRow = 12;
    public final int screenWidth = maxScreenCol * tileSize; // 768px
    public final int screenHeight = maxScreenRow * tileSize; // 576px

    // PARAMÈTRES DU MONDE (WORLD)
    public final int maxWorldCol = 50;
    public final int maxWorldRow = 50;

    // FPS
    int FPS = 60;

    // SYSTÈME
    public TileManager tileM;
    public keyHandler keyH = new keyHandler(this);
    public Sound music = new Sound();
    public Sound SE = new Sound();
    public CollisionChecker cChecker;
    public assetSetter aSetter;
    public UI ui = new UI(this);
    Thread gameThread;

    // ENTITÉS ET OBJETS
    public Player player;
    public SuperObject obj[] = new SuperObject[10];

    // ÉTAT DU JEU
    public int gameState;
    public final int playState = 1;
    public final int pauseState = 2;

    public gamePanel() {
        this.setPreferredSize(new Dimension(screenWidth, screenHeight));
        this.setBackground(Color.black);
        this.setDoubleBuffered(true);
        this.addKeyListener(keyH);
        this.setFocusable(true);

        // INITIALISATION DES OBJETS (L'ordre est important !)
        // On les crée ici pour être sûr que 'this' est bien prêt
        tileM = new TileManager(this);
        player = new Player(this, keyH);
        cChecker = new CollisionChecker(this);
        aSetter = new assetSetter(this);
    }

    public void setupGame() {
        aSetter.setObject();
        playMusique(0); // Assure-toi que l'index 0 existe dans tes fichiers sons
        gameState = playState;
    }

    public void startGameThread() {
        gameThread = new Thread(this);
        gameThread.start();
    }

    @Override
    public void run() {
        double drawInterval = 1000000000.0 / FPS;
        double delta = 0;
        long lastTime = System.nanoTime();
        long currentTime;

        while (gameThread != null) {
            currentTime = System.nanoTime();
            delta += (currentTime - lastTime) / drawInterval;
            lastTime = currentTime;

            if (delta >= 1) {
                update();
                repaint();
                delta--;
            }
        }
    }

    public void update() {
        if (gameState == playState) {
            player.update();
        }
        if (gameState == pauseState) {
            // Rien pour le moment
        }
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;

        // DESSIN DES TUILES (En premier pour être en dessous)
        tileM.draw(g2);

        // DESSIN DES OBJETS
        for (int i = 0; i < obj.length; i++) {
            if (obj[i] != null) {
                obj[i].draw(g2, this);
            }
        }

        // DESSIN DU JOUEUR
        player.draw(g2);

        // DESSIN DE L'INTERFACE (En dernier pour être au-dessus de tout)
        ui.draw(g2);

        g2.dispose();
    }

    // MÉTHODES DE SON
    public void playMusique(int i) {
        music.setFile(i);
        music.play();
        music.loop();
    }

    public void stopMusique() {
        music.stop();
    }

    public void playSE(int i) {
        SE.setFile(i);
        SE.play();
    }
}