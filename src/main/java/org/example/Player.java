package org.example;

import javafx.scene.Group;
import javafx.scene.paint.Color;
import javafx.scene.text.Text;

public class Player {

    public static final int HEALTH_TEXT_POSITION_X = 100;
    public static final int HEALTH_TEXT_POSITION_Y = 50;
    public static final int RESOURCES_TEXT_POSITION_X = 100;
    public static final int RESOURCES_TEXT_POSITION_Y = 100;
    public static final int DEFAULT_FONT_SIZE = 24;

    private int hp;
    private int resources = 10;
    private boolean gameOver = false;
    private Group root;

    private final Text hpText = new Text(HEALTH_TEXT_POSITION_X, HEALTH_TEXT_POSITION_Y, "Health: " + hp);
    private final Text resourcesText = new Text(RESOURCES_TEXT_POSITION_X, RESOURCES_TEXT_POSITION_Y, "Health: " + hp);

    public Player(int hp, Group root) {
        this.hp = hp;
        this.root = root;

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
        resourcesText.setText("resources: " + resources);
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
