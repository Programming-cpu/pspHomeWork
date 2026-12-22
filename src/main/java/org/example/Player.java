package org.example;

import javafx.scene.Group;
import javafx.scene.paint.Color;
import javafx.scene.text.Text;

public class Player {

    public static final int DEFAULT_FONT_SIZE = 24;

    private int hp;
    private int resources = 10;
    private boolean gameOver = false;

    private final Text hpText = new Text();
    private final Text resourcesText = new Text();

    public Player(int hp, Group root) {
        this.hp = hp;

        hpText.setFill(Color.WHITE);
        hpText.setStyle("-fx-font-size: " + DEFAULT_FONT_SIZE + "px;");
        root.getChildren().add(hpText);

        resourcesText.setFill(Color.WHITE);
        resourcesText.setStyle("-fx-font-size: " + DEFAULT_FONT_SIZE + "px;");
        root.getChildren().add(resourcesText);
    }

    public boolean isGameOver() {
        return gameOver;
    }

    public Text getHpText() {
        return hpText;
    }

    public Text getResourcesText() {
        return resourcesText;
    }

    public void takeDamage(int damage) {
        hp -= damage;
        if (hp <= 0) {
            hp = 0;
            gameOver = true;
        }
    }
    public void managePlayer(){
        hpText.setText("Health: " + hp);
        resourcesText.setText("Resources: " + resources);
    }
    public void addResources(){
        resources++;
    }
    public boolean buyTower(int cost){
        if(resources-cost < 0){
            return false;
        }
        resources -= cost;
        return true;
    }

}
