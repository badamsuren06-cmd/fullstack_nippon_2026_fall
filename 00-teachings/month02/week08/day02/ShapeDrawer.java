/**
 * BlueJ shapes классыг ашиглан давталтаар дүрс зурах класс.
 */
public class ShapeDrawer {
    
    /**
     * Өгөгдсөн тооны тойргуудыг хэвтээ тэнхлэгийн дагуу зэрэгцүүлэн зурна.
     * Эхний тойрог x = 40, y = 100 байрлалд, диаметр нь 30 байна.
     * Тойрог бүр өмнөхөөсөө 45 пикселээр баруун тийш шилжинэ.
     */
    public void drawCircleRow(int count) {
        // TODO 1: count удаа давтах for давталт бичнэ үү
        
        
        // Санамж: Circle анх үүсэхдээ (20, 60) байрлалд байдаг тул moveHorizontal / moveVertical ашиглана.
        for(int i = 0; i < count; i++) {
            // TODO 2: Давталт бүрт шинэ Circle объект үүсгэнэ үү
            Circle circle = new Circle();
            circle.changeSize(30);
            // TODO 3: Хэмжээг нь 30 болгож, тохирох (x, y) байрлалд зөөж, харагдах (makeVisible) болгоно уу
            int moveX = (40 + i * 45) - 20;
            int moveY = 100 - 20;
            circle.moveHorizontal(moveX);
            circle.moveVertical(moveY);
            circle.makeVisible();
        }
        
    }
}