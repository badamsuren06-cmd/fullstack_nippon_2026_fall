
/**
 * Write a description of class StepTracker here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class StepTracker
{
    private int[] dailySteps;
    
    public StepTracker(){
        dailySteps = new int[7];
    }
    
    // recordSteps гэдэг 
    // Input: int dayIndex, int steps
    // Output: boolean
    
    // тухайн өдөрт нь хэдэн алхам алхсаныг хадгал
    // анхаарах зүйлс index нь 0 болон 6-гаас хэтэрч болохгүй
    // хэрвээ амжилттай хадгалсан бол true, бусад үед false
    // буцаана
    public boolean recordSteps(int dayIndex, int steps){
        if(dayIndex>=0 && dayIndex < dailySteps.length && steps > 0){
            dailySteps[dayIndex] = steps;
            return true;
        }
        return false;
    }
    
    // getTotalSteps гэдэг
    // input: null
    // output: int
    // for loop ашиглаад өдрүүдийн нийт алхамыг бодож үр дүнг буцаадаг байна
    public int getTotalSteps(){
        int sum = 0;
        for(int i = 0; i < dailySteps.length; i++){
            sum = sum + dailySteps[i];
        }
        return sum;
    }
    
    
    
}