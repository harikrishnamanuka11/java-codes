import java.util.*;

class Box<T> {
    T value;

    Box(T value) {
        this.value = value;
    }

    void display() {
        System.out.println(value);
    }
}

class Main {
    public static void main(String[] args) {

        // Generic Box
        Box<Integer> b1 = new Box<>(100);
        Box<String> b2 = new Box<>("Java");

        System.out.println("Box Values:");
        b1.display();
        b2.display();

        // HashMap
        HashMap<String, Integer> students = new HashMap<>();

        students.put("Koushik", 90);
        students.put("Rahul", 85);
        students.put("Arun", 95);

        System.out.println("\nStudent Marks:");

        for (Map.Entry<String, Integer> entry : students.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }
    }
}