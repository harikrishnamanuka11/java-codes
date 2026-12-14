public class genericDemo2{

// 1. Define the generic method using a type parameter <T>
public static <T> void printArray(T[] array) {
for (T element : array) {
System.out.print(element + " ");
}
System.out.println();
}

public static void main(String[] args) {
// 2. Create arrays of different data types (Must use reference types/wrapper classes)
Integer[] intArray = {1, 2, 3, 4, 5};
String[] stringArray = {"Java", "Python", "C++", "Go"};
Double[] doubleArray = {1.1, 2.2, 3.3};

// 3. Call the same generic method with different array types
System.out.print("Integer Array: ");
printArray(intArray);

System.out.print("String Array: ");
printArray(stringArray);

System.out.print("Double Array: ");
printArray(doubleArray);
}
}