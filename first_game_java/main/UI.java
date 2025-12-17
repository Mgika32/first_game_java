package main;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;

import object.OBJ_key;

public class UI {

    gamePanel gp;
    Graphics2D g2;
    Font arial_40;
    public boolean messageOn = false;
    public String message = "";
    int messageCounter = 0;
    public String color = "white";
    public boolean gameFinished = false;

    public UI(gamePanel gp){
        this.gp = gp;
        arial_40 = new Font("Arial", Font.PLAIN, 40);
        
    }

    public void showMessage(String text){
        message = text;
        messageOn = true;

    }

    public void draw(Graphics2D g2){

       this.g2 = g2;

       g2.setFont(arial_40);
       g2.setColor(Color.white);

       if (gp.gameState == gp.playState) {
            //do playstate stuff
       }
       if(gp.gameState == gp.pauseState) {
            drawPauseScreen();
        }
    }

    public void drawPauseScreen() {
        String text = "PAUSED";
        int x;
        g2.setFont(g2.getFont().deriveFont(Font.PLAIN, 80F));

        x = getXForCenteredText(text);
        int y = gp.screenHeight/2;

        g2.drawString(text, x,y);
    }

    public int getXForCenteredText(String text) {
        int x;

        int length = (int)g2.getFontMetrics().getStringBounds(text, g2).getWidth();
        x = gp.screenWidth/2 - length/2;
        return x;
    }

}


