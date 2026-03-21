package edu.sdccd.cisc191;

//Abstract parent class for all shapes
//Implements the Measurable interface

public abstract class Shape implements Measurable  {

    String name;

    //Constructor sets the shape name
    Shape (String name) {
        this.name = name;
    }

    //Abstract methods (subclasses will implement these)
    public abstract double area();
    public abstract double perimeter();

    //Returns the description of the shape
    public String describe() {
        return name;
    }

    //Override toString so the printed objects will have descriptions
    @Override
    public String toString() {
        return describe();
    }
}

