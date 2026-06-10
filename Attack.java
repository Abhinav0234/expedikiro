/*The Attack class was created by Rohit Shivarajkumar. This class represents attacks
of which can be deployed in battle by the player with each one having a name along
with a minimum and maximum damage value that it can impose on the enemy. The class
consists of a three-argument consturctor initializing the name, minimumDamage, and
maximumDamage. It also presents a method to generate random damage amounts within
the specified range when the attack is used. */
public class Attack {
    /*Instance Variables for Attack class which store the name of the attack,
    and range of possible damage the attack can deal with minimumDamage and
    maximumDamage*/
    private String name;
    private int minimumDamage;
    private int maximumDamage;
    /*Creates Attack object with specified name and damage range with
    the initialization of minimumDamage and maximumDamage. Preconditions
    include that the name is not null and that minDmg is less than or
    equal to maxDmg. Postconditions include that a new Attack is created
    with the given values. The name parameter stores the name of the attack
    so be assinged to this.name. The minDmg parameter stores the minimum
    damage the attack can deal to be stored in minimumDamage. The maxDmg
    parameter stores maximum damage the attack can deal to be stored in
    maximumDamage.*/
    public Attack(String name, int minDmg, int maxDmg) {
        this.name = name;
        this.minimumDamage = minDmg;
        this.maximumDamage = maxDmg;
    }
    /*The getDamage() method created by Rohit Shivarajkumar generates
    random value for the damage within the attack's damage range. Preconditions
    include that minimumDamage and maximumDamage are valid bounds and
    Postconditions include the returning of a random integer between
    minimumDamage and maximumDamage inclusive using the DamageHelper class's
    randomDamage() static method, This method returns random damage value
    within the specified range.*/
    public int getDamage() {
        return DamageHelper.randomDamage(minimumDamage,maximumDamage);
    }
    /*Getter method thar returns name of the attack which has a precondition that
    the attack has been initialized and a postcondition that the name of the
    attack is returned.*/
    public String getName() {
        return this.name;
    }
}