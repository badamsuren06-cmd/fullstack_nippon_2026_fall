
public class MongolianFlagPicture {

    private Square[] flagTiles;

    private Triangle flame;
    private Triangle leftFlame;
    private Triangle rightFlame;
    private Triangle topTriangle;
    private Triangle bottomTriangle;

    private Circle sun;
    private Circle moon;
    private Circle moonMask;
    private Circle yinYang;
    private Circle yinRed;
    private Circle yinDotYellow;
    private Circle yinDotRed;

    public MongolianFlagPicture() {
        flagTiles = new Square[18];

        flame = new Triangle();
        leftFlame = new Triangle();
        rightFlame = new Triangle();
        topTriangle = new Triangle();
        bottomTriangle = new Triangle();

        sun = new Circle();
        moon = new Circle();
        moonMask = new Circle();
        yinYang = new Circle();
        yinRed = new Circle();
        yinDotYellow = new Circle();
        yinDotRed = new Circle();
    }

    public void draw() {

        // 1. DRAW THE FLAG
        // 6 columns x 3 rows = 300 x 150
        // Red - Blue - Red

        int index = 0;

        for (int y = 75; y < 225; y += 50) {
            for (int x = 0; x < 300; x += 50) {

                Square tile = new Square();

                if (x < 100 || x >= 200) {
                    tile.changeColor("red");
                } else {
                    tile.changeColor("blue");
                }

                tile.changeSize(50);
                tile.moveHorizontal(x - 60);
                tile.moveVertical(y - 50);
                tile.makeVisible();

                flagTiles[index] = tile;
                index++;
            }
        }

        // 2. SOYOMBO SYMBOL

        // A. Flame
        flame.changeColor("yellow");
        flame.changeSize(18, 14);
        flame.moveHorizontal(-7);
        flame.moveVertical(70);
        flame.makeVisible();

        leftFlame.changeColor("yellow");
        leftFlame.changeSize(12, 9);
        leftFlame.moveHorizontal(-21);
        leftFlame.moveVertical(80);
        leftFlame.makeVisible();

        rightFlame.changeColor("yellow");
        rightFlame.changeSize(12, 9);
        rightFlame.moveHorizontal(7);
        rightFlame.moveVertical(80);
        rightFlame.makeVisible();

        // B. Sun
        sun.changeColor("yellow");
        sun.changeSize(20);
        sun.moveHorizontal(20);
        sun.moveVertical(90);
        sun.makeVisible();

        // C. Crescent Moon
        moon.changeColor("yellow");
        moon.changeSize(30);
        moon.moveHorizontal(15);
        moon.moveVertical(107);
        moon.makeVisible();

        moonMask.changeColor("red");
        moonMask.changeSize(27);
        moonMask.moveHorizontal(19);
        moonMask.moveVertical(100);
        moonMask.makeVisible();

        // D. Upper Triangle
        topTriangle.changeColor("yellow");
        topTriangle.changeSize(18, 26);
        topTriangle.moveHorizontal(-23);
        topTriangle.moveVertical(136);
        topTriangle.makeVisible();

        // E. Upper Horizontal Bar
        drawBar(35, 164);
        drawBar(41, 164);
        drawBar(47, 164);
        drawBar(53, 164);

        // F. Left and Right Pillars
        drawPillar(22);
        drawPillar(72);

        // G. Yin-Yang (approximation)
        yinYang.changeColor("yellow");
        yinYang.changeSize(28);
        yinYang.moveHorizontal(6);
        yinYang.moveVertical(158);
        yinYang.makeVisible();

        yinRed.changeColor("red");
        yinRed.changeSize(22);
        yinRed.moveHorizontal(12);
        yinRed.moveVertical(161);
        yinRed.makeVisible();

        // Small contrasting dots
        yinDotYellow.changeColor("yellow");
        yinDotYellow.changeSize(7);
        yinDotYellow.moveHorizontal(13);
        yinDotYellow.moveVertical(164);
        yinDotYellow.makeVisible();

        yinDotRed.changeColor("red");
        yinDotRed.changeSize(7);
        yinDotRed.moveHorizontal(7);
        yinDotRed.moveVertical(178);
        yinDotRed.makeVisible();

        // H. Lower Horizontal Bar
        drawBar(35, 191);
        drawBar(41, 191);
        drawBar(47, 191);
        drawBar(53, 191);

        // I. Lower Triangle
        bottomTriangle.changeColor("yellow");
        bottomTriangle.changeSize(18, 26);
        bottomTriangle.moveHorizontal(-23);
        bottomTriangle.moveVertical(172);
        bottomTriangle.makeVisible();
    }

    // Draw horizontal bar using small squares
    private void drawBar(int x, int y) {

        Square bar = new Square();

        bar.changeColor("yellow");
        bar.changeSize(6);
        bar.moveHorizontal(x - 60);
        bar.moveVertical(y - 50);
        bar.makeVisible();
    }

    // Draw vertical pillars
    private void drawPillar(int x) {

        for (int y = 150; y <= 207; y += 7) {

            Square block = new Square();

            block.changeColor("yellow");
            block.changeSize(7);
            block.moveHorizontal(x - 60);
            block.moveVertical(y - 50);
            block.makeVisible();
        }
    }
}
