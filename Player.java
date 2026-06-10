import java.awt.*;
import javax.swing.*;
import java.util.*;
/*This Player class created by Rohit Shivarajkumar represents the player character
in the game, extending the Entity superclass and includes player-specific behavior
such as healing and updating animation states.*/
public class Player extends Entity {
    /*This constructor initializes the Player object with health, position, size,
    and animation settings, and sets the player image. int health parameter stores
    health of player, xPos stores x position of the player, yPos store the y position
    of the player, width stores width of the player, height stores the height of
    the player, and fTimer serves as argument to be stored for the purpose
    as an animation timer for flashing effects.*/
    public Player(int health, int xPos, int yPos, int width, int height, int fTimer) {
        super(health, xPos, yPos, width, height, fTimer);
        this.setImage("Character.png");
    }
    /*This method increases the health of the player by a specified amount
    without exceeding the maximum health limit of 100 given precondition
    that amount is not negative, Postconditions include that the
    player HP increases but does not exceed 100. The int amount parameter 
    stores the amount of health to restore.*/
    public void heal(int amount) {
        hp += amount;
        if (hp > 100) {
            hp = 100;
        }
    }
    /*This method updates player animation state each frome with precondition
    that player exists and postcondition that flash timer is decreased if active.*/
    public void update() {
        if (flashTimer > 0) {
            flashTimer--;
        }
    }
}