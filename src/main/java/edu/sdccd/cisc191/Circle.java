package edu.sdccd.cisc191;

// Circle inherits from Shape
public class Circle extends Shape {

    private final double radius;

    // Constructor
    public Circle(String name, double radius) {
        super(name); // calls Shape constructor

    // Must have valid inputs
        if(radius <= 0){
            throw new IllegalArgumentException("Radius must be positive");
        }

        this.radius = radius;
    }

    // Area of a circle
    @Override
    public double area() {
        return Math.PI * radius * radius;
    }

    // Circumference
    @Override
    public double perimeter() {
        return 2 * Math.PI * radius;
    }

    // Description of circle
    @Override
    public String describe() {
        return "Circle " + name;
    }

    // Check if two circles are equal
    @Override
    public boolean equals(Object obj) {

        // Check if object is a circle
        if (!(obj instanceof Circle other)) return false;

        // Compare radius values
        return this.radius == other.radius;
    }
}

