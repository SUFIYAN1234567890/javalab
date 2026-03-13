class Rectangle {
    double length;
    double breadth;

    // Method to calculate area
    double area() {
        return length * breadth;
    }

    // Method to calculate perimeter
    double perimeter() {
        return 2 * (length + breadth);
    }
}

class main {
    public static void main(String[] args) {

        Rectangle rect = new Rectangle();

        rect.length = 6;
        rect.breadth = 12;

        double area = rect.area();
        double perimeter = rect.perimeter();

        System.out.println("Area of given rectangle: " + area);
        System.out.println("Perimeter of given rectangle: " + perimeter);
    }
}
