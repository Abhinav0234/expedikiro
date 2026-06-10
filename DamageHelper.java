/* DamageHelper class was created by Rohit Shivarajkumar where this utility class
provides static helper methods for generating random damage values and probability
based outcomes by centralizing randomness logic in the code to reduce redundancy, 
and improve the program's modularity which is the design principle of breaking 
complex systems like our project into smaller, independent, and interchangable
parts. Hence, it allows reuse across a multitude of classes in the program
for random logic for attacks, damage, and enemies.
*/
public class DamageHelper {
    /*This static method generates random integer damage value within a given range
    with a precondition that minimum is less than or equal to maximum, and a postcondition
    that it returns a random nuber between minimum and maximum, inclusive. One
    parameter "int minimum" stores minimum possible damage while "int maximum" stores
    the maximum possible damage.*/
    public static int randomDamage(int minimum, int maximum) {
        return (int) (Math.random() * (maximum - minimum + 1)) + minimum;
    }
    /*This static method determines whether an event occurs based on probability
    with preconditions that prob is between 0.0 and 1.0, and postconditions such that
    it returns true with probability equal to prob and false otherwise. The prob
    parameter is the probability of the event occuring from 0.0 to 1.0. The method
    returns true if the event occurs and false otherwise.*/
    public static boolean chance(double prob){
        return Math.random() < prob;
    }
}