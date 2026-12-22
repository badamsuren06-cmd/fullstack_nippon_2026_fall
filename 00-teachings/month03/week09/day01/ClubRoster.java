
import java.util.ArrayList;  
/**
 * Write a description of class ClubRoster here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class ClubRoster
{
    // members гэдэг String төрлийн утгуудыг авдаг private field байг.
    private ArrayList<String> members;
    
    // Constructor дотор тухайн members -ийг шинээр үүсгэнэ
    public ClubRoster(){
        members = new ArrayList();
    }
    // 1. addMember гэдэг нэртэй Input: String name Output: байхгүй
    // энэхүү функц нь members дээр нэрийг хадгална
    // Гэхдээ тухайн name нь  null бас хоосон биш байх үед л нэмнэ
    public void addMember(String name){
        members.add(name);
    }
    
    // 2. removeMember гэдэг нэртэй Input: String name, Output: boolean
    // тэгээд тухайн нэрийг нь устгадаг байна. members.remove функцыг бас ашиглаж болно.
    public boolean removeMember(String name){
        return members.remove(name);
    }
    // 3. getMemberCount гэдэг нэртэй одоо байгаа members-ийн доторх агуулгын тоог
    // буцаадаг байна. Input: --- Output: int
    public int getMemberCount(){
        return members.size();
    }
    // Тест нь
    
}