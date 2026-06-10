import java.awt.*;
import javax.swing.*;
import java.util.*;
/*The BossEnemy class which was created by Rohit Shivarajkumar
which represents a boss kind of subclass that extends the Enemy class and introduces
advanced behaviors like multiple attack types, phase system (two phases with different
difficulty controlled by heavier attacks becoming more common and less
effective parrying, and special attack mechanics. The boss grows stronger
and gains novel abilities with the decrease in its health*/
public class BossEnemy extends Enemy {
    //Stores curent phase of boss which determines its behavior and attack patterns
    private int phase = 1;
    /*Initializes the BossEnemy with position, 
    size, and health while setting the image*/
    public BossEnemy(int health, int xPos, int yPos, int width, int height, int fTimer) {
        super(health, xPos, yPos, width, height, fTimer);
        this.setImage("EnemyWizard.png");
    }
    /*This method generates heavy attack with higher damage given Precondition that DamageHelper
    is available and a postcondition that it returns a random high damage value. */
    public int heavyAttack() {
        return DamageHelper.randomDamage(15, 30);
    }
    /*This method generates quick with lower damage with a Precondition that DamageHelper
    is available and a Postcondition that it returns a random low damage value.*/
    public int quickAttack(){
        return DamageHelper.randomDamage(8,15);
    }
    /*This method generates a powerful special attack with very high damage with
    preconditions that DamageHelper is available, and Postconditions that it
    returns a random high damage value*/
    public int specialAttack(){
        return DamageHelper.randomDamage(25,45);
    }
    /*Selects which attack the boss will use based on its phase and randomness.
    Preconditions include that the Boss has been initialized and phase is defined.
    Postconditions include that an attack is chosen and its damage value is returned.*/
    public int chooseAttack(){
        updatePhase();
        double val = Math.random();
        if (phase==1){
            if(val<0.6){
                return quickAttack();
            } else {
                return heavyAttack();
            }
        } else {
            if (val < 0.4) {
                return quickAttack();
            } else if (val < 0.8) {
                return heavyAttack();
            } else {
                return specialAttack();
            }
        }
    }
    /*Updates boss phase based on remaining health with Preconditions including that
    the Boss health is valid, and postconditions that phase changes to 2 if health is
    below half.*/
    public void updatePhase(){
        if(getHP()<getMaxHP()/ 2){
            phase=2;
        }
    }
    /*This method checks if the boss is in an enraged state with preconditions
    that Boss health is valid and postconditions that it returns true if health
    is below one third of its maximum health, and false otherwise.*/
    public boolean isEnraged(){
        return getHP()< (getMaxHP() / 3);
    }
    /*This method determines if the boss performs an unblockable attack with a
    precondition that Phase is defined and postconditoions that it returns true
    based on probability depending on the phase. Hence, it returns true if the
    attack is unblockable and false otherwise.*/
    public boolean isUnblockableAttack(){
        return Math.random()<(phase==2?0.4:0.2);
    }
}