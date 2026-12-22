public class SailboatPicture {
    private Square ocean;
    private Square hull;
    private Triangle mainSail;
    private Triangle frontSail;
    private Circle sun;

    public SailboatPicture() {
        ocean = new Square();
        hull = new Square();
        mainSail = new Triangle();
        frontSail = new Triangle();
        sun = new Circle();
    }

    public void draw() {
        // 1. Ocean water across the bottom
        ocean.changeColor("blue");
        ocean.changeSize(300);
        ocean.moveHorizontal(-60);
        ocean.moveVertical(160);
        ocean.makeVisible();

        // 2. Boat hull floating on the water
        hull.changeColor("red");
        hull.changeSize(70);
        hull.moveHorizontal(70);
        hull.moveVertical(110);
        hull.makeVisible();

        // 3. Large main sail
        mainSail.changeColor("yellow");
        mainSail.changeSize(80, 60);
        mainSail.moveHorizontal(120);
        mainSail.moveVertical(65);
        mainSail.makeVisible();

        // 4. Smaller front sail
        frontSail.changeColor("green");
        frontSail.changeSize(55, 40);
        frontSail.moveHorizontal(80);
        frontSail.moveVertical(90);
        frontSail.makeVisible();

        // 5. Sun in the top-left sky
        sun.changeColor("yellow");
        sun.changeSize(45);
        sun.moveHorizontal(-20);
        sun.moveVertical(-10);
        sun.makeVisible();
    }
}