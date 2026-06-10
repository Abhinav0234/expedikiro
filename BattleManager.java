/*This BattleManager class was authored by Rohit Shivarajkumar and Abhinav Boora
which manages all battle related logic between the player and the enemy from
damage calculations, attack selections, and determination of whether or not
either the player or enemy are defeated in combat, and hence serves as the 
keystone system for combat interactions in our turn-based battle game.*/
public class BattleManager {
    /*Instance variables store references for player and enemy objects along with
    storing the name of the enemy's present attack.*/
    private Player player;
    private Enemy enemy;
    private String enemyAttack;
    
    /*Created by Rohit Shivarajkumar, 
    this two-parameter constructor initializes BattleManager objects with 
    player and enemy objects participating in combat, with a set of Preconditions
    that Player and Enemy objects must not be null and Postconditions that
    BattleManager is ready and capable of managing battle interactions for
    the game. The Player p argument is the player object while the Enemy e
    argument is the enemy object. enemyAttack is initialized to an empty
    string to be changed later amid enemy attackd.*/
    public BattleManager(Player p, Enemy e) {
        this.player = p;
        this.enemy = e;
        this.enemyAttack = "";
    }
    /*Created by Rohit Shivarajkumar, this playerAttack method andles player 
    attacking enemy. Preconditions include that the attack is not null
    and enemy exists, and Postcondiitons include that enemy takes damage based
    on the attack and the damage value is returned.*/
    public int playerAttack(Attack attack) {
        int damage = attack.getDamage();
        enemy.takeDamage(damage);
        return damage;
    }
    /*
    Calculates the damage of the enemy's attack without applying
    it to the player. Also determines which attack is to be used
    by the enemy. Preconditions include that the Enemy exists
    and that DamageHelper metods are available for randomDamage()
    and chance() static methods, and Postcondiitons include that
    it retrns the calculated damage and sets enemyAttack name. This
    method returns the amount of damage the enemy will deal, and was
    created by Abhinav Boora.
    */
    public int getPendingEnemyDamage(){
        int damage=0;
        if (DamageHelper.chance(0.5)) {
            damage = DamageHelper.randomDamage(5,15);
            enemyAttack = "Toxic Spray";
        } else {
            damage = DamageHelper.randomDamage(10,25);
            enemyAttack = "Omnislash";
        }
        if (DamageHelper.chance(0.2)){
            damage*=2;
        }
        return damage;
    }
    /*Applies damages player if parry timer runs out
    after an enemy attack with preconditions that the Player  
    exists and damage is not negative, along with Postconditions
    that the PlayerHP is reduced by the given damage amount. The 
    damage parameter dictats the amount to damage to apply. This
    method was written by Rohit Shivarajkumar*/
    public void applyDamageToPlayer(int damage){
        player.takeDamage(damage);
    }
    /*This method, created by Rohit Shivarajkumar, checks if the 
    player has died. Precondition is that Player must exist while
    the PostConditions are that it returns true if player HP is 0
    or less and is false if otherwise*/
    public boolean isPlayerDead() {
        return player.getHP() <= 0;
    }
    /*THis method, created by Rohit Shivarajkumar, checks if the enemy has died
    with Preconditions that the Enemy exists and Postconditions that it returns
    true if enemyHP is 0 or less, and returns false if otherwise.*/
    public boolean isEnemyDead() {
        return enemy.getHP() <= 0;
    }
    /*This getter method created by Rohit Shivarajkumar returns the
    name of the enemy's current attack with a precondition that an
    enemy attack has been selected and a postcondition that the attack
    name is returned.*/
    public String getEnemyAttack(){
        return enemyAttack;
    }
}