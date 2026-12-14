class Box<T> { // Generic class; T represents a type

T value; // value can store the type specified for T

Box(T value) {

this.value = value; // Assign the parameter value to the instance variable

}

void display() {

System.out.println("Value: " + value);

}

}

public class GenericDemo  {

public static void main(String[] args) {

Box<Integer> b1 = new Box<>(100);
// b1 is a Box where T is Integer

Box<String> b2 = new Box<>("Hello");
// b2 is a Box where T is String

b1.display();

b2.display();

}

}