
/**
 * Write a description of class Student here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Student
{
    private String studentName; /// field
    private int age;
    private boolean isMale;
    private double grades;
    
    //  зөвхөн оюутны нэрийг аваад 18тай, дандаа эрэгтэй, 0 grades-тэй
    // constructor үүсгэнэ үү
    public Student(String name){
        studentName = name;
        age = 18;
        isMale = true;
        grades = 0.0;
    }
    
    // зөвхөн оюутны нэр болон насны утгыг аваад эмэгтэй 0 grades-тэй 
    // объект үүсгэдэг constructor (байгуулагч функц) бичнэ үү.
    public Student(String name, int studentAge){
        studentName = name;
        age = studentAge;
        isMale = false;
        grades = 0.0;
    }
    // Одоо grades = 0.0 байдаг гэхдээ бусад утгуудыг аргументаар
    // аваад объект үүсгэдэг constructor бичнэ үү
    public Student(String name, int studentAge, boolean isStudentMale){
        studentName = name;
        age = studentAge;
        isMale = isStudentMale;
        grades = 0.0;
    }
    // Хамгийн сүүлд бүх утгуудыг нь аваад object үүсгэдэг
    // constructor бичнэ үү.
    public Student(String name, int studentAge, boolean isStudentMale, double studentGrades){
        studentName = name;
        age = studentAge;
        isMale = isStudentMale;
        grades = studentGrades;
    }
    
    public void calculateGrades(){
        if (grades >= 0 && grades < 60){
            System.out.println('F');
        } else if (grades >= 60 && grades < 70) {
            System.out.println('D');
        } else if (grades >= 70 && grades < 80) {
            System.out.println('C');
        } else if (grades >= 80 && grades < 90) {
            System.out.println('B');
        } else if (grades >= 90 && grades <= 100) {
            System.out.println('A');
        } else {
            System.out.println("No grades");
        }
    }
    // getAge гэдэг нэртэй нэрийг нь буцаадаг 
    // функц бичээд дуудна уу
    public int getAge(){
        return age;
    }
    
    public String getName(){
        return studentName;
    }
    
    public void printInfo(){
        String name = getName(); // function call
        int age = getAge();
        System.out.println(name + " is " + age + " years old. " + " has grades of " + grades);
    }
}