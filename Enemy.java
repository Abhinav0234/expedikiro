import java.awt.*;
import javax.swing.*;
import java.util.*;
/*This Enemy class was authored by Rohit Shivarajkumar which represents a standard 
enemy in the battle system. It extends the Entity systema and adds features such 
as a posture system and a parry system. These mechanics are utilized in 
ascertaining when the enemy can be critically attacked.*/
public class Enemy extends Entity {
    /*These instance variables store the enemy's present posture, max posture,
    and its parry system utilzied for handling parry mechanics and posture changes
    during combat.*/
    private int posture;
    private int maxPosture;
    private Parry parrySystem;

    /*This six-argument constructor initializes Enemy objects with health, position,
    size, and animation settings. It also initializes posture and parry system.
    Preconditions include that parameters are valid values for
    health. positon, and size while Postconditions include that the
    Enemy is fully initialized. int health parameter stores health of enemy,
    xPos stores the x position of enemy, yPos stores y position of the enemy,
    width stores the width of the enmy, height stores height of the enemy,
    and the fTImer serves as an animation timer for the flashig effects
    that occur when taking damage.*/
    public Enemy(int health, int xPos, int yPos, int width, int height, int fTimer) {
        super(health, xPos, yPos, width, height, fTimer);
        this.posture = 0;
        this.maxPosture = 100;
        this.parrySystem=new Parry(100);
        this.setImage("EnemyWizard.png");
    }
    /*This getter method returns the enemy's parry system with a precondition
    that the Parry system has been initialized, and postconditions that the Parry
    object is returned.*/
    public Parry getParrySystem(){
        return this.parrySystem;
    }
    /*This method updates the enemy animation state each frame with a precondition
    that Enemy exists and a postcondition that Flash timer is decreased if active.*/
    public void update() {
        if (flashTimer > 0) {
            flashTimer--;
        }
    }
    
   
}