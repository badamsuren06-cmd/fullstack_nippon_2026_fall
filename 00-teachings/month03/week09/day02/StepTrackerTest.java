

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * The test class StepTrackerTest.
 *
 * @author  (your name)
 * @version (a version number or a date)
 */
public class StepTrackerTest
{
   // testCase 1 
    // testInitialStepsAreZero -> 0
   @Test
   public void testInitialStepsAreZero(){
       StepTracker st = new StepTracker();
       assertEquals(0, st.getTotalSteps());
   }
    // testCase 2
    // testRecordValidSteps: Даваа гаригт -> 5000, Бүтэн сайнд 7500
    // 12500-г нийт болж байгааг шалгах
   @Test
   public void testRecordValidSteps(){
       StepTracker st = new StepTracker();
       st.recordSteps(0, 5000);
       st.recordSteps(6, 7500);
       assertEquals(12500, st.getTotalSteps());
   }
    // testCase 3
    // testInvalidDayOrNegativeStepsRejected 
    // assert false -> -1, 3000
    // assert false -> 7, 3000
    // assert false -> 2, -100
    // assert equals -> 0, totalSteps
   @Test
   public void testInvalidDayOrNegativeStepsRejected(){
       StepTracker st = new StepTracker();
       assertFalse(st.recordSteps(-1, 3000));
       assertFalse(st.recordSteps(7, 3000));
       assertFalse(st.recordSteps(2, -100));
       assertEquals(0, st.getTotalSteps());
   }
   /// GymLockerRow гэдэг класс байна
   // owners гэдэг String array төрөлтэй field байна
   // Constructor нь lockerCount гэдэг параметр аваад тухайн field-ийг 
   // хэдэн locker-той вэ гэдгийг бэлдэж өгнө
   // 1. assignLocker 
   // Input: int index, String memberName
   // Output: boolean
   // IndexOutofbound алдаа гаргаж болохгүй. memberName нь хоосон утгатай байж
   // болохгүй
   // хэрвээ бүх зүйл ок бол түүнийг true буцаадаг болгоорой. Бусад үед false
   
   // 2. countOccupied
   // Input: null
   // Output: int
   // хэдэн ширхэг locker аль хэдийн хүнтэй вэ гэдгийг шалгах функц
   
}