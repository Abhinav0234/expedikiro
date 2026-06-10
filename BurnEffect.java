/*This class was authored by Rohit Shivarajkumar and represents a burn status
effect that deals damage over time to an enemy, extending the StatusEffect class
and subsequently applies periodic damage during its duration.*/
public class BurnEffect extends StatusEffect {
    /*Instance variable storing amount of damage the burn 
    effect deals each time it is applied*/
    private int damage;
    /*This two-argument constructor creates BurnEffet with a specified duration
    and damage with preconditions that the Duration and damage values are valid
    and not negative, and postconditons that BurnEffect is initialized with
    given values, The int d argument of the constructor stores the duration of
    the burn effect while the int dmg parameter dictates the damage dealt each
    hit of the BurnEffect*/
    public BurnEffect(int d, int dmg){
        super(d,30);
        this.damage=dmg;
    }
    /*This method applies burn damage to the enemy with a precondition that
    Enemy object is not null and postconditions that enemy takes damage from the
    burn effect. The Player p parameter stores the player which is not used in this
    effect which serves as the implementation of the abstract apply method in the
    StatusEffect abstract superclass. The Enemy e parameter stores enemy receiving
    the burn damage.*/
    @Override
    public void apply(Player p, Enemy e){
        e.takeDamage(3);
    }
    /*Returns name of this status effect with no Preconditions, and a
    Postcondition that it returns the string "Burn"*/
    @Override
    public String getName(){
        return "Burn";
    }
}