
/**
 * Write a description of class Animal here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Animal
{
    private String name;
    
    public Animal(String name){
        this.name = name;
    }
    
    public String getName(){
        return name;
    }
    
    public String sound(){
        return "...";
    }
    
    // animal үүсгээд нэр өгөөд дараа нь тэр нэрийг нь sound-ийг нь шалгаад test pass болгоно уу
    
}