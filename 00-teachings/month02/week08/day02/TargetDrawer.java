/**
 * Нэг төвтэй, өнгө нь сөөлжлөх квадрат бай зурна.
 */
public class TargetDrawer {

    /**
     * Төв нь (150, 150) цэг дээр байрлах rings ширхэг квадрат зурна.
     * Хамгийн гадна талын квадратын хэмжээ 200 байх ба дотогшлох тусам 30-аар багасна.
     * Тэгш дугаартай (i % 2 == 0) үед "red", сондгой үед "yellow" өнгөтэй байна.
     */
    public void drawTarget(int rings) {
        
        // TODO 1: rings удаа давтах for давталт бичнэ үү
        for(int i = 0; i < rings; i++){
            // TODO 2: Тухайн давталтын квадратын хэмжээг бодно: size = 200 - (i * 30)
            int size = 200 - (i * 30);
            // Хэрэв size <= 0 бол зурахгүй (break хийх эсвэл if шалгах)
            if(size <= 0){
                break;
            }
            // TODO 3: Square үүсгэж хэмжээ, өнгө, төвлөрсөн байрлалыг тохируулна уу
            Square s = new Square();
            s.changeSize(size);
            // Санамж: Square анх (60, 50) байрлалд үүсдэг. Төвийг (150, 150) байлгахын тулд
            // зүүн дээд булан нь (150 - size / 2, 150 - size / 2) байх ёстой.
            int targetX = 150 - (size / 2);
            int targetY = 150 - (size / 2);
            if(i % 2 == 0){
                s.changeColor("green");
            } else {
                s.changeColor("yellow");
            }
            
            s.moveHorizontal(targetX - 60);
            s.moveVertical(targetY - 50);
            s.makeVisible();
        }
    }
}