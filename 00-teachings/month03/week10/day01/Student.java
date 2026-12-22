
/**
 * Write a description of class Student here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Student extends Person
{
    // instance variables - replace the example below with your own
    private String school;
    
    public Student(String name, String school){
        super(name);
        this.school = school;
    }

    public String getSchool() {
        return school;
    }
    
    
    @Override
    public String describe() {
        return super.describe() + ", " + getSchool();
    }
}