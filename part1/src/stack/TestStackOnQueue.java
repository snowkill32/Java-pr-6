package stack;

public class TestStackOnQueue {
    public static void main(String[] args) {
        StackOnQueue stack = new StackOnQueue();
        stack.push(10);
        stack.push(20);

        System.out.println("Вершина без удаления: " + stack.top());
        System.out.println("Удалённый элемент: " + stack.pop());
        System.out.println("Стек пуст: " + stack.empty());
        System.out.println("Элементы от вершины к основанию: " + stack);
    }
}
