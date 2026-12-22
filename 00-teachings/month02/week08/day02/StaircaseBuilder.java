/**
 * Зүүн доод талаас баруун дээш өгсөх шат зурна.
 */
public class StaircaseBuilder {

    /**
     * steps ширхэг гишгүүртэй шат зурна.
     * Гишгүүр бүр 25x25 хэмжээтэй "blue" өнгөтэй Square байна.
     * Эхний гишгүүр (50, 220) байрлалд эхэлнэ.
     * Дараагийн гишгүүр бүр баруун тийш 25, дээшээ (y хасагдана) 25 пикселээр шилжинэ.
     */
    public void buildStairs(int steps) {
        // TODO 1: steps удаа давтах for давталт бичнэ үү
        for (int i = 0; i < steps; i++){
            // TODO 2: Square үүсгэж хэмжээг 25, өнгийг "blue" болгоно уу
            Square step = new Square();
            step.changeSize(25);
            step.changeColor("blue");
            // TODO 3: (50 + i * 25, 220 - i * 25) координат руу зөөж харагдуулна уу
            int targetX = 50 + (i * 25);
            int targetY = 220 - (i * 25);
            // Санамж: Square анх (60, 50) байрлалд үүсдэг.
            step.moveHorizontal(targetX - 60);
            step.moveVertical(targetY - 50);
            step.makeVisible();
        }
    }
}