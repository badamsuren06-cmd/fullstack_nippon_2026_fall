public class RobotPicture {
    private Square head;
    private Square neck;
    private Square mouth;
    private Circle leftEye;
    private Circle rightEye;
    private Circle antennaBall;
    private Triangle nose;

    public RobotPicture() {
        head = new Square();
        neck = new Square();
        mouth = new Square();
        leftEye = new Circle();
        rightEye = new Circle();
        antennaBall = new Circle();
        nose = new Triangle();
    }

    public void draw() {
        // 1. Robot head & neck
        head.changeColor("blue");
        head.changeSize(120);
        head.moveHorizontal(60);
        head.moveVertical(50);
        head.makeVisible();

        neck.changeColor("black");
        neck.changeSize(40);
        neck.moveHorizontal(100);
        neck.moveVertical(170);
        neck.makeVisible();

        // 2. Antenna ball on top
        antennaBall.changeColor("red");
        antennaBall.changeSize(25);
        antennaBall.moveHorizontal(108);
        antennaBall.moveVertical(20);
        antennaBall.makeVisible();

        // 3. Two glowing eyes
        leftEye.changeColor("yellow");
        leftEye.changeSize(25);
        leftEye.moveHorizontal(80);
        leftEye.moveVertical(75);
        leftEye.makeVisible();

        rightEye.changeColor("yellow");
        rightEye.changeSize(25);
        rightEye.moveHorizontal(135);
        rightEye.moveVertical(75);
        rightEye.makeVisible();

        // 4. Triangle nose
        nose.changeColor("green");
        nose.changeSize(25, 25);
        nose.moveHorizontal(120);
        nose.moveVertical(110);
        nose.makeVisible();

        // 5. Square mouth
        mouth.changeColor("red");
        mouth.changeSize(30);
        mouth.moveHorizontal(105);
        mouth.moveVertical(135);
        mouth.makeVisible();
    }
}