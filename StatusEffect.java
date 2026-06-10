/*The StatusEffect class created by Rohit Shivarajkumar. This abstract class
represents status effect that may be dealt onto entities in the game, providing
general functionality such as duration tracking and timed effect application
while permitting subclasses such as BurnEffect and PoisonEffect to define
certian behaviors such as the abstract apply() and getName() methods*/
public abstract class StatusEffect {
    /*Instance variables storing duration of effect, timer for when effect
    should trigger, and interval between each tick of the effect.*/
    protected int duration;
    protected int hitTimer;
    protected int hitInterval;
    /*This two-argument constructor initializes a StatusEffect with duration
    and hit interval with preconditions that duration and interval are not
    negative, and postconditions that status effect is initialized and ready
    to update over time. The int d parameter stores duration of the effect and
    the int i parameter stores the interval between effect applictions.*/
    public StatusEffect(int d, int i) {
        this.duration = d;
        this.hitTimer = i;
        this.hitInterval = i;
    }
    /*Checks if status effect is still active with a preconditions
    that duration has been initialized, postconditions that the method
    returns true if duration is greater than 0.*/
    public boolean isActive(){
        return duration>0;
    }
    /*This method decreases duration of the effect by one with preconditions
    that the duration is greater than or equal to 0 and postconditions
    that duration is reduced by one.*/
    public void reduceDuration(){
        duration--;
    }
    /*This method updates status effect each frame and applies its effect
    until the timer reaches zero given preconditions that Player and Enemy
    objects are valid, and postconditions that effect is applied at
    intervals and duration decreases, The Player p parameter stores
    player affected by the effect and the Enemy e parameter stores the 
    enemy affected by the effect.*/
    public void update(Player p, Enemy e){
        hitTimer--;
        if(hitTimer<=0){
            apply(p,e);
            duration--;
            hitTimer=hitInterval;
        }
    }
    /*This abstract method defines how the status effect impacts entities
    which has a precondition that it must be implemented by all subclasses
    and a postcondition that it applies effect specific behaviour.*/
    public abstract void apply(Player p, Enemy e);
    /*This abstract getter method returns name of the status effect with
    a precondition that it must be implemented by all subclasses and 
    postconditions that the method returns a string represents the effect name.*/
    public abstract String getName();
}