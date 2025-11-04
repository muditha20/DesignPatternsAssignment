public class FactoryMethodDemo {
    public static void main(String[] args){
         ShapeFactory factory = new ShapeFactory();  // Create a factory object
         Shape shape1 = factory.getShape("CIRCLE"); // Ask the factory to create shapes
         shape1.draw();

        Shape shape2 = factory.getShape("RECTANGLE");
        shape2.draw();

        Shape shape3 = factory.getShape("SQUARE");
        shape3.draw();


    }
}

interface Shape { // Common interface for all shapes
    void draw();
}

class Circle implements Shape{ // Concrete classes implementing the Shape interface
    public void draw() {
        System.out.println("Draw Circle");
    }
}

class Square implements Shape{

    public void draw() {
        System.out.println("Draw Square");
    }
}

class Rectangle implements Shape{

    public void draw() {
        System.out.println("Draw Rectangle");
    }
}

class ShapeFactory { // Factory class responsible for creating objects based on input
    public Shape getShape(String shapeType) {
        if (shapeType == null) {
            return null;
        }
        // Decide which Shape object to create based on user input
        if (shapeType.equalsIgnoreCase("CIRCLE")) {
            return new Circle();
        } else if (shapeType.equalsIgnoreCase("RECTANGLE")) {
            return new Rectangle();
        } else if (shapeType.equalsIgnoreCase("SQUARE")) {
            return new Square();
        }
        return null;
    }

}