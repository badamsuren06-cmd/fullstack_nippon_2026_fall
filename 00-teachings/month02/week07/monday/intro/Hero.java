
/**
 * Write a description of class Hero here.
 *
 * @author (Khangaikhuu)
 * @version (a version number or a date)
 */
public class Hero
{
    private String name; // char[] name fields
    private int health;
    private int gold;
    
    // Constructor
    public Hero(String heroName){
        name = heroName;
        health = 100;
        gold = 0;
    }
    
    // default constructor
    public Hero(){
        name = "Khangaikhuu";
        health = 100;
        gold = 0;
    }
    
    public void findGold(int amount) {
        gold = gold + amount;
        System.out.println(name + " found" + amount + " gold! Total:" + gold);
    }
    
    public void takeDamage(int damage){
        health = health - damage;
        System.out.println(name + " took" + damage + " damage! Health:" + damage);
    }
    
    public void drinkPotion(){
        health = health + 25;
        System.out.println(name + " drank a potion Health:" + health);
    }
    
    
}