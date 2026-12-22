public class PineTreePicture {
    private Square grass;
    private Square trunk;
    private Triangle bottomBranches;
    private Triangle topBranches;
    private Circle sun;

    public PineTreePicture() {
        grass = new Square();
        trunk = new Square();
        bottomBranches = new Triangle();
        topBranches = new Triangle();
        sun = new Circle();
    }

    public void draw() {
        // Grass ground
        grass.changeColor("green");
        grass.changeSize(300);
        grass.moveHorizontal(-60);
        grass.moveVertical(180);
        grass.makeVisible();

        // Sun
        sun.changeColor("yellow");
        sun.changeSize(45);
        sun.moveHorizontal(-20);
        sun.moveVertical(-10);
        sun.makeVisible();

        // Tree trunk
        trunk.changeColor("black");
        trunk.changeSize(40);
        trunk.moveHorizontal(100);
        trunk.moveVertical(140);
        trunk.makeVisible();

        // Bottom branches
        bottomBranches.changeColor("green");
        bottomBranches.changeSize(80, 110);
        bottomBranches.moveHorizontal(120);
        bottomBranches.moveVertical(95);
        bottomBranches.makeVisible();

        // Top branches
        topBranches.changeColor("green");
        topBranches.changeSize(70, 90);
        topBranches.moveHorizontal(120);
        topBranches.moveVertical(55);
        topBranches.makeVisible();
    }
}