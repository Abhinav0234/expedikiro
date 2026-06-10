/*The Parry class was created by Abhinav which manages the parry and posture system
for enemies, tracking posture buildup, detects successful parries, and determines when
an enemy's posture is broken which allows for powerful follow-up attacks
such as critical attacks by the player*/
public class Parry {
    /*Instance variables storing the current posture, max posture, and whether or
    not the posture is broken. These values determine when special actions such as
    finishers can occur.*/
    private int currentPosture;
    private int maxPosture;
    private boolean isPostureBroken;
    /*One-parameter constructor initializing parry system with a maximum posture
    value with a precondition that maxPosture is a positive integer, and a
    postcondition that Parry system starts with 0 posture and is not broken. The
    int maxPosture parameter stores and passes-in the maximum posture before 
    breaking.*/
    public Parry(int maxPosture){
        this.currentPosture =0;
        this.maxPosture=maxPosture;
        this.isPostureBroken=false;
    }
    /*This method determinres whether a parry action was performed within an
    allowed timing window. Preconditions includes that frame values and allowedWindow
    must be valid and postconditions include that the method returns true
    if timing is within allowed range. The attackFrame parameter stores the frame
    when the attack occured, playerInputFrame parameter stores the frame when the
    player pressed the key, and the allowedWindow parameter stores the maximum
    allowed difference, all of which are longs. The method returns true if the
    parry timing is valid, and is otherwise false.*/
    public boolean checkParryTiming(long attackFrame,long playerInputFrame, long allowedWindow){
        long timingDifference=Math.abs(attackFrame-playerInputFrame);
        return timingDifference<= allowedWindow;
    }
    /*This method applies posture damage when a parry is successful including
    precondition that postureDamage is not negative, and a postcondition that
    posture increases and may become broken. The int posture damage parameter
    stores the amount of posture damage applied, and the method returns
    true if posture is broken, and is otherwise false.*/
    public boolean applyParry(int postureDamage){
        if (isPostureBroken){
            return true;
        }
        currentPosture+= postureDamage;
        if (currentPosture>=maxPosture){
            currentPosture=maxPosture;
            isPostureBroken=true;
            return true;
        }
        return false;
    }
    /*This method deals heavy damage to the enemy when posture is broken with the
    precondition that enemy exists and posture is broken, and a postcondition that
    enemy takes significant damage and posture is reset. The Enemy enemy parameter
    stores the nemy receiving damage, and the int enemyMaxHp parameter stores the
    maximum HP of the enemy.*/
    public void doFinisher(Enemy enemy, int enemyMaxHp){
        if (isPostureBroken){
            int damage=(int)(enemyMaxHp*0.50);
            enemy.takeDamage(damage);
            resetPosture();
        }
    }
    /*Applies a large amount of posture damage during a special counter with a
    precondition that heavyPostureDamage is not negative and a postcondition that
    posture increases significantly. The int heavyPostureDamage parameter stores
    the posture damage applied.*/
    public void doSpecialCounter(int heavyPostureDamage){
        applyParry(heavyPostureDamage);
    }
    /*This method resets the posture values to default with no preconditions and
    postcondition that posture is reset and no longer broken.*/
    public void resetPosture(){
        this.currentPosture=0;
        this.isPostureBroken=false;
    }
    /*This method returns the current posture value with a precondition that the
    parry system exists and postcondition that current posture is returned.*/
    public int getCurrentPosture(){
        return currentPosture;
    }
    /*This method returns the maximum posture value with a precondition that the
    parry system exists, and a postcondition that the maximum posiiton is returned.*/
    public int getMaxPosture(){
        return maxPosture;
    }
    /*This method checks if posture is broken with a precondition that parry system exists and
    postcondition that it returns true if broken, and returns false otherwise.*/
    public boolean isPostureBroken(){
        return isPostureBroken;
    }
    /*This method reduces posture when the player fails to parry with precondition
    that amt is not negative and a postcondition that posture decreases but does
    not go below 0, and postureBroken may reset. The int amt parameter stores and
    passes the amount of posture to reduce.*/
    public void reducePosture(int amt) {
        currentPosture -= amt;
        if (currentPosture < 0) {
            currentPosture = 0;
        }
        if (currentPosture < maxPosture) {
            isPostureBroken = false;
        }
    }
}