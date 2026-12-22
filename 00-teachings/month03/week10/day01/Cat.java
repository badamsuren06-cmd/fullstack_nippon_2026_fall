
/**
 * Write a description of class Cat here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Cat extends Animal
{
    public Cat(String name){
        super(name);
    }

    @Override
    public String sound(){
        return "Miau Miau";
    }
}