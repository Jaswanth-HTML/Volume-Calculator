import java.util.Scanner;

class Shape {
    public double getVolume() {
        return 0.0;
    }
}

class Cube extends Shape {
    private double side;

    public void setSide(double side) {
        if (side > 0) {
            this.side = side;
        } else {
            System.out.println("Side must be positive.");
        }
    }

    public double getSide() {
        return side;
    }

    @Override
    public double getVolume() {
        return side * side * side;
    }
}

class Cuboid extends Shape {
    private double length;
    private double width;
    private double height;

    public void setLength(double length) {
        if (length > 0) {
            this.length = length;
        } else {
            System.out.println("Length must be positive.");
        }
    }

    public double getLength() {
        return length;
    }

    public void setWidth(double width) {
        if (width > 0) {
            this.width = width;
        } else {
            System.out.println("Width must be positive.");
        }
    }

    public double getWidth() {
        return width;
    }

    public void setHeight(double height) {
        if (height > 0) {
            this.height = height;
        } else {
            System.out.println("Height must be positive.");
        }
    }

    public double getHeight() {
        return height;
    }

    @Override
    public double getVolume() {
        return length * width * height;
    }
}

class Cylinder extends Shape {
    private double radius;
    private double height;

    public void setRadius(double radius) {
        if (radius > 0) {
            this.radius = radius;
        } else {
            System.out.println("Radius must be positive.");
        }
    }

    public double getRadius() {
        return radius;
    }

    public void setHeight(double height) {
        if (height > 0) {
            this.height = height;
        } else {
            System.out.println("Height must be positive.");
        }
    }

    public double getHeight() {
        return height;
    }

    @Override
    public double getVolume() {
        return Math.PI * radius * radius * height;
    }
}

public class VolumeCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Cube input and calculation
        Cube cube = new Cube();
        System.out.print("Enter side of the cube: ");
        cube.setSide(scanner.nextDouble());
        System.out.printf("Cube Volume: %.2f%n%n", cube.getVolume());

        // Cuboid input and calculation
        Cuboid cuboid = new Cuboid();
        System.out.print("Enter length of the cuboid: ");
        cuboid.setLength(scanner.nextDouble());
        System.out.print("Enter width of the cuboid: ");
        cuboid.setWidth(scanner.nextDouble());
        System.out.print("Enter height of the cuboid: ");
        cuboid.setHeight(scanner.nextDouble());
        System.out.printf("Cuboid Volume: %.2f%n%n", cuboid.getVolume());

        // Cylinder input and calculation
        Cylinder cylinder = new Cylinder();
        System.out.print("Enter radius of the cylinder: ");
        cylinder.setRadius(scanner.nextDouble());
        System.out.print("Enter height of the cylinder: ");
        cylinder.setHeight(scanner.nextDouble());
        System.out.printf("Cylinder Volume: %.2f%n", cylinder.getVolume());

        scanner.close();
    }
}