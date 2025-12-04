package Labs;

public class Car {
    public static final String BLACK = "Black";
    public static final String WHITE = "White";
    public static final String PINK = "Pink";
    public static final String RED = "Red";
    public static final String BLUE = "Blue";

    private String color;
    private String model;
    private int year;
    private final String vin;
    private static int totalCars = 0;

    public Car(String color, String model, int year, String vin) {
        if (color.equals(BLACK) || color.equals(WHITE) || color.equals(PINK)
                || color.equals(RED) || color.equals(BLUE)) {
            this.color = color;
        } else {
            this.color = BLACK;
        }

        if (year >= 1900) {
            this.year = year;
        } else {
            System.out.println("Enter a valid year");
            this.year = 1900;
        }

        this.model = model;
        this.vin = vin;
        totalCars++;
    }

    public Car(String color, String model, int year) {
        this(color, model, year, "VIN" + totalCars+1);
        totalCars++;
    }

    public String getModel() {return model;}
    public int getYear() {return year;}
    public String getVin() {return vin;}
    public static int getTotalCars() {return totalCars;}
    public String getColor() {return color;}

    public void setColor(String color) {
        if (color.equals(BLACK) || color.equals(WHITE) || color.equals(PINK)
                || color.equals(RED) || color.equals(BLUE)) {
            this.color = color;
        } else {
            this.color = BLACK;
        }
    }

    @Override
    public String toString() {
        return year + " " + color + " " + model + " (VIN: " + vin + ")";
    }


    public static void main(String[] args) {
        System.out.println("Total cars at start: " + Car.getTotalCars()); //0

        Car car1 = new Car("PINK", "Toyota", 2020);
        Car car2 = new Car("GREEN", "Ford", 2022, "CUSTOM99"); //invalid color -> black
        Car car3 = new Car(Car.BLUE, "Tesla", 2023, "EV2023");

        System.out.println(car1);
        System.out.println(car2);
        System.out.println(car3);

        car1.setColor("YELLOW"); //invalid -> remain PINK
        car1.setColor(Car.WHITE); //valid
        System.out.println(car1);

        System.out.println("Total cars created: " + Car.getTotalCars()); //3
    }
}

/*
Reflection Questions
1. Vin is declared as final because once it's declared we don't want to change it anymore, so
it becomes immutable.
2. We can't use this.totalCars in static context because since getTotalCars is static, it only
belongs to the class, not the object, so you'll have to call it using class plus dot operator.
3. If we forgot the this. in the constructor, the parameter will be hidden away and nothing changes.
4. We validate color in both the constructor and setter because we don't want invalid colors to come
in when creating an object or changing its attribute.
 */