package Unit5;

public class Circle {
    private int x, y;
    private double radius;
    private double height;

    //default constructor: make a unit circle
    public Circle() {
        x = 0;
        y = 0;
        radius = 1;
    }

    //general purpose constructor
    public Circle (int a, int b, int r) {
        x = a;
        y = b;
        radius = r;
    }

    public Circle (int r, int h) {
        radius = r;
        height = h;
    }

    public double getBaseArea() {
        return Math.PI * Math.pow(radius, 2);
    }

    public double getVolume() {
        return getBaseArea() * height;
    }

    public double getArea() {
        return Math.PI * Math.pow(radius, 2);
    }

    public boolean isInCircle(int m, int n) {
        return Math.sqrt(Math.pow(m - x, 2) + Math.pow(n - y, 2)) < radius;
    }

    public void translate(int dx, int dy) {
        x += dx;
        y += dy;
    }

    public void scaleTheRadius(double factor){
        radius *= factor;
    }



    public int getX() {return x;}
    public void setX(int x) {this.x = x;}
    public int getY() {return y;}
    public void setY(int y) {this.y = y;}
    public double getRadius() {return radius;}
    public void setRadius(double radius) {this.radius = radius;}
    public double getHeight() {return height;}
    public void setHeight(double height) {this.height = height;}

    public static void main(String[] args) {
        Circle unitCircle = new Circle(); //unit circle
        Circle c = new Circle(5,6,10);

        System.out.println(unitCircle.getArea());
        System.out.println(c.getArea());

        System.out.println("The position of circle 2 is: x = "
                + c.getX() + " y = " + c.getY());
        c.translate(5,6);
        System.out.println("The position of circle 2 is: x = "
                + c.getX() + " y = " + c.getY());
        double oldR = c.getRadius();
        c.scaleTheRadius(5);
        double newR = c.getRadius();
        System.out.println("Old radius before scaling: " + oldR);
        System.out.println("New reaius after scaling: " + newR);

        Circle cylinder = new Circle(2,9);
        cylinder.setHeight(10);
        System.out.println("The radius of this cylinder: " + cylinder.getRadius());
        System.out.println("The height of this cylinder: " + cylinder.getHeight());
        System.out.println("The volume of this cylinder: " + cylinder.getVolume());
    }

}