package object;

import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.image.BufferedImage;

import main.gamePanel;

public class SuperObject {

    public BufferedImage image;
    public String name;
    public boolean collision = false;
    public int worldX, worldY;
    public Rectangle solidArea = new Rectangle(0,0,48,48);
    public int solidAreaDefautlX = 0;
    public int solidAreaDefautlY = 0;
    

    public void draw(Graphics2D g2, gamePanel gp) {

            int screenX = worldX - gp.player.worldX + gp.player.screenX;
            int screenY = worldY - gp.player.worldY + gp.player.screenY;

            if (worldX > gp.player.worldX - gp.player.screenX - 48 && 
                worldX < gp.player.worldX + gp.player.screenX + 48 &&
                worldY > gp.player.worldY - gp.player.screenY - 48 && 
                worldY < gp.player.worldY + gp.player.screenY + 48) {
                g2.drawImage(image , screenX, screenY, gp.tileSize, gp.tileSize, null);
        }

    }

}
