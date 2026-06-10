/*The Entity class created by Rohit Shivarajkumar and Abhinav Boora serves as the 
superclass for all entities in the game such as players and enemies, providing
shared properties such as health, position, size, and image along with general
functionality foe ntities such as taking damage, drawing the entity, and managing
other miscellaneous items such as status effects*/
import java.awt.*;
import javax.swing.*;
import java.util.*;
public class Entity {
    /*Instance variables storing entity health, position, size, image, animation
    timing, and all active status effects.*/
    protected int hp, maxHp, x, y, width, height, flashTimer;
    protected Image img;
    protected ArrayList<StatusEffect> effects=new ArrayList<>();
    /*Initializes an Entity with health, position, size, and animation
    settings with preconditon that provided values are valid with a health
    greater than or equal to zero and positive dimensions. Postconditions include
    that the Entity is intiialized and prepared for utilization. Parameters include
    health which stores the initial health of the entity, xPos which stores
    the x position of the entity, yPos which stores the y position of the entity,
    width storing the width of the entity, height storing the height of the entity,
    and fTImer which serves as a variable which will bestored in
    this.flashTimer as the flash animation timer when taking damage.*/
    public Entity(int health, int xPos, int yPos, int width, int height, int fTimer) {
        this.hp = health;
        this.maxHp = health;
        this.x = xPos;
        this.y = yPos;
        this.width = width;
        this.height = height;
        this.flashTimer = fTimer;
    }
    /*This method reduces entity health by particular amount and triggers flash
    effect. Preconditions include that damage is not negative and postconditions
    include that hp is decreased but not below 0, and the flash timer is set
    to 6. The parameter int damage passes in the amount of damage taken.*/
    public void takeDamage(int damage) {
        hp -= damage;
        if (hp < 0) {
            hp = 0;
        }
        flashTimer = 6;
    }
    /*Draws the entity on the screen using its image or a default rectangle if
    no image is set with precondition that the Graphics g object is valid and
    postcondition that Entity is rendered at its posiiton. Graphics g parameter
    is the graphics object used for drawing the entity.*/
    public void draw(Graphics g){
        if (img != null){
            g.drawImage(img,x,y,width,height,null);
        } else{
            g.setColor(Color.GRAY);
            g.fillRect(x,y,width,height);
        }
    }
    /*This method sets image of entity using file path with preconditions that
    path refers to a valid image file, and postconditions that Entity's image is
    updated. String path parameter passes in the file path of the image.*/
    public void setImage(String path){
        img = new ImageIcon(path).getImage();
    }
    /*This method adds status effect to entity with precondition that StatusEffect
    object is not null and Postconditions that the effect is added to the entity's
    effect list. The parameter StatusEffect e is the status effect to add.*/
    public void addEffect(StatusEffect e){
        effects.add(e);
    }
    /*This method updates and applies all active status effects on entity,
    removing any that expire with preconditon that Player and Enemy objects are
    valid and a postcondition that active effects are applied and expired ones
    removed. The parameter Player p parameter is the player affected by effects 
    while the Enemy e is the enemy affected by effects.*/
    public void applyEffects(Player p, Enemy e){
        for (int i=effects.size() - 1; i>=0;i--){
            StatusEffect effect = effects.get(i);
            effect.update(p,e);
            if(!effect.isActive()){
                effects.remove(i);
            }
        }
    }
    /*Checks if entity currently has a particular status effect.
    Precondition is that effect name cannot be null. Postconditions include that
    the method returns true if the effect exist and false otherwise. The parameter
    n represents the name of the effect to check. The method returns true if the
    effect is present, and otherwise false.*/
    public boolean hasEffect(String n){
        for(StatusEffect e : effects){
            if(e.getName().equals(n)){
                return true;
            }
        }
        return false;
    }
    /*Returns width of entity with precondition that entity has been initialized
    and postcondition that width value is returned.*/
    public int getWidth() {
        return this.width;
    }
    /*Returns height of entity with precondition that entity has been initialized.
    Postcondition is that the height value is returned.*/
    public int getHeight(){
        return this.height;
    }
    /*Return current health of the entity. Precondition that entity has been
    initialized. Postcondition is that the current HP value is returned.*/
    public int getHP() {
        return this.hp;
    }
    /*Sets health of entity with precondition that health is a valid interger
    value and a postcondition that entity's HP is updated to the given value. The
    int health parameter stores the passed in new health value. Does not return
    anything.*/
    public void setHP(int health) {
        this.hp = health;
    }
    /*Sets the x coordinate of the entity with precondition that xPos is a valid
    position value and postcondition that entity's x position is updated, and 
    parameter int xPos that stores the passed-in new x coordinate.*/
    public void setX(int xPos) {
        this.x = xPos;
    }
    /*Sets y coordinate of entity with precondiiton that yPos is a valid position
    index and postcondition that entity's y position is updated and a yPos parameter
    that stores the passed-in new y coordinate.*/
    public void setY(int yPos) {
        this.y = yPos;
    }
    /*Returns the x coordinate of the entity. Precondition is that Entity must 
    have been initialized and postcondition that the x posiiton is returned by
    the method.*/
    public int getX() {
        return this.x;
    }
    /*Returns the y coordinate of the entity. Precondition is that Entity must
    have been initialized and psotcondition that the y position is returned by
    the method.*/
    public int getY() {
        return this.y;
    }
    /*Returns maximum health of the entity, precondition that maxHP has been
    initialized and postcondition that the maximum HP value is returned*/
    public int getMaxHP(){
        return this.maxHp;
    }
    /*Resets entity's health back to its maximum value with precondition that
    maxHp has been initialized, and postcondition that hp is restored to full
    health.*/
    public void reset() {
        this.hp = this.maxHp;
    }
}