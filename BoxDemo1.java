 class Box1 {
    double width;
    double height;
    double depth;
    double volume() {
        return width * height * depth;
    }
    void setDimensions(double w, double h, double d) {
        width = w;
        height = h;
        depth = d;
    }
}
public class BoxDemo1 {
    public static void main(String[] args) {
        Box1 box1 = new Box1();
        Box1 box2 = new Box1();

        box1.setDimensions(10, 20, 15);
        box2.setDimensions(3, 6, 9);

        double vol;

        vol = box1.volume();
        System.out.println("Volume of box1 is " + vol);

        vol = box2.volume();
        System.out.println("Volume of box2 is " + vol);
    }
}

