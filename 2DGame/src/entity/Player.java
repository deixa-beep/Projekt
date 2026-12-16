package entity;

import main.GamePanel;
import main.inputHandler;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;

public class Player extends Entity{

    GamePanel gp;
    inputHandler keyH;

    public Player(GamePanel gp, inputHandler keyH){

        this.gp = gp;
        this.keyH = keyH;

        setDefault();
        getPlayerImage();
    }

    public void setDefault() {

        x = 100;
        y = 100;
        speed = 4;
        direction = "down";
    }

    public void getPlayerImage(){

        try {

            idle = ImageIO.read(getClass().getResourceAsStream("/res/player/playerStand.png"));
            up1 = ImageIO.read(getClass().getResourceAsStream("/res/player/playerUp_1.png"));
            up2 = ImageIO.read(getClass().getResourceAsStream("/res/player/playerUp_2.png"));
            down1 = ImageIO.read(getClass().getResourceAsStream("/res/player/playerDown_1.png"));
            down2 = ImageIO.read(getClass().getResourceAsStream("/res/player/playerDown_2.png"));
            left1 = ImageIO.read(getClass().getResourceAsStream("/res/player/playerLeft_1.png"));
            left2 = ImageIO.read(getClass().getResourceAsStream("/res/player/playerLeft_2.png"));
            right1 = ImageIO.read(getClass().getResourceAsStream("/res/player/playerRight_1.png"));
            right2 = ImageIO.read(getClass().getResourceAsStream("/res/player/playerRight_2.png"));


        }catch (IOException e){
            e.printStackTrace();
        }

    }
    public void update() {

        if(keyH.upPress)   {
            direction = "up";
            y -= speed;
        }else if(keyH.downPress)   {
            direction = "down";
            y += speed;
        }else if(keyH.rightPress)  {
            direction = "right";
            x += speed;
        }else if(keyH.leftPress){
            direction = "left";
            x -= speed;
        }else{
            direction = "idle";
        }

        spriteCounter++;
        if(spriteCounter > 20){
            if(spriteNum==1) {
                spriteNum = 2;
            } else if (spriteNum == 2) {
                spriteNum = 1;
            }
            spriteCounter = 0;
        }
    }

    public void draw(Graphics2D g2) {

        BufferedImage image = null;

        switch (direction) {
            case "up":
                if (spriteNum == 1) {
                    image = up1;
                }
                if (spriteNum == 2) {
                    image = up2;
                }
                break;
            case "down":
                if (spriteNum == 1){
                    image = down1;
                }
                if (spriteNum == 2){
                    image = down2;
                }
                break;
            case "left":
                if (spriteNum == 1) {
                    image = left1;
                }
                if (spriteNum == 2){
                    image = left2;
                }
                break;
            case "right":
                if (spriteNum == 1) {
                    image = right1;
                }
                if (spriteNum == 2){
                    image = right2;
                }
                break;
            case "idle":
                image = idle;

        }
        g2.drawImage(image, x, y, gp.tileSize, gp.tileSize, null);
    }
}