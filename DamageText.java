/*The DamageTextClass authored by Zack Imtiaz represents floting damage text that appears
when an entity takes damage, moving upward overtime and disappears after set duration
to provide aesthetically pleasing visual feedback for the player during the combat
processes of the game.*/
import java.awt.*;

public class DamageText {
    /*Instance variables that store positon of the text including
    the x and y posiiton, the damage value being displayed, and timer
    that determines how long the text remaines visible.*/
    private int x, y, value, timer;
    /*This 4-parameter constructor initializes a DamageText object with position,
    value, and display duration. Preconditions are that the parameters are valid values
    for position, damage value to display, and the time. Postconditions are that
    DamageText is created and ready to animate accordingly. The four parameters
    include the xPos which stores the x coordinate of the text, yPos which stores
    the y coordinate of the text, txt which stores the damage value to display,
    and time which stores how long the text should remain visible, all of which
    are int arguments.*/
    public DamageText(int xPos, int yPos, int txt, int time) {
        this.x = xPos;
        this.y = yPos;
        this.value = txt;
        this.timer = time;
    }
    /*This method updates posiiton and lfietime of the damage text with a
    precondition that DamageText object exists and postconditions include the text
    moves upward and its timer decreases.*/
    public void update() {
        y -= 2;
        timer--;
    }
    /*This method draw the damage text on the screen. The precondition is that
    Graphics object is valid, and the postconditions include that the damage value
    is displayed at its current position. The Graphics g parameter stores the graphics
    object used for drawing.*/
    public void draw(Graphics g) {
        g.drawString("-" + value, x, y);
    }
    /*Checks whether the damage text should still be displyaed. Preconditions include
    that Timer has been intiialized and postcondiitons include that it will return
    true if timer is greater than 0, false otherwise. Hence, it returns true if the text
    is still visiblke, and otherwise false.*/
    public boolean isAlive() {
        return timer > 0;
    }
}