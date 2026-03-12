package edu.sdccd.cisc191;

// Rectangle inherits from Shape
public class Rectangle extends Shape {

    private final double width;
    private final double height;

    // Constructor initializes rectangle dimensions
    public Rectangle(String name, double width, double height){
        super(name);
        this.width = width;
        this.height = height;
    }

    // Area of rectangle
    @Override
    public double area(){
        return width * height;
    }

    // Perimeter of rectangle
    @Override
    public double perimeter(){
        return 2 * (width + height);
    }

    // Describe rectangle with name
    @Override
    public String describe(){
        return "Rectangle[" + name + "]";
    }

    @Override
    public boolean equals(Object obj){
        if(!(obj instanceof Rectangle other)) return false;
        return this.width == other.width && this.height == other.height;
    }
}