package edu.sdccd.cisc191;

// Triangle inherits from Shape
public class Triangle extends Shape {

    private final double a;
    private final double b;
    private final double c;

    // Constructor sets the triangle side lengths
    public Triangle(String name, double a, double b, double c){
        super(name);

        // should check for invalid inputs
        if (name == null || name.trim().isEmpty() || a < 0 || b < 0 || c < 0) {
            throw new IllegalArgumentException("Invalid Input for Triangle Parameter");
        } 

        this.a = a;
        this.b = b;
        this.c = c;
    }

    // Calculate area of triangle
    @Override
    public double area(){
        double s = (a + b + c) / 2;
        return Math.sqrt(s * (s - a) * (s - b) * (s - c));
    }

    // Perimeter of triangle
    @Override
    public double perimeter(){
        return a + b + c;
    }

    // Describe triangle with name
    @Override
    public String describe(){
        return "Triangle[" + name + "]";
    }

    @Override
    public boolean equals(Object obj){
        if(!(obj instanceof Triangle other)) return false;
        return this.a == other.a && this.b == other.b && this.c == other.c;
    }
}