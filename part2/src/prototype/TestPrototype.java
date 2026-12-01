package prototype;

public class TestPrototype {
    public static void main(String[] args) {
        Circle circle = new Circle(3);
        Circle circleCopy = circle.clone();
        Rectangle rectangle = new Rectangle(4, 6);
        Rectangle rectangleCopy = rectangle.clone();

        System.out.println("Копии до изменения:");
        System.out.println(circleCopy);
        System.out.println(rectangleCopy);

        circleCopy.setRadius(7);
        rectangleCopy.setWidth(8);
        rectangleCopy.setHeight(10);

        System.out.println();
        System.out.println("Оригиналы после изменения копий:");
        System.out.println(circle);
        System.out.println(rectangle);
        System.out.println("Изменённые копии:");
        System.out.println(circleCopy);
        System.out.println(rectangleCopy);
    }
}
