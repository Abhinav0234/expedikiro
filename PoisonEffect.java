/*The PoisonEffect class created by Rohit Shivarajkumar represents a poison
status effect which deals damage over time to the player, extending
the StatusEffect class and deals periodically applied damage to the player
over time during its duration*/
public class PoisonEffect extends StatusEffect{
    /*This constructor creates a PoisonEffect with a particular duration
    with Precondition that duration value is not negative and 
    a Postcondition that PoisonEffect is initialized and prepared to 
    deal damage over time.*/
    public PoisonEffect(int d){
        super(d,30);
    }
    /*Applies poison damage to the player overriding the apply() method
    from the abstract StatusEffect class given a precondition that
    Player object is not null and a postcondition that Player takes
    damage from the poison effect.*/
    @Override
    public void apply(Player p,Enemy e){
        p.takeDamage(2);
    }
    /*Getter method that returns the name of this status effect with no
    precondition and postcondition that the method returns the string
    "Poison".*/
    @Override
    public String getName(){
        return "Poison";
    }
}