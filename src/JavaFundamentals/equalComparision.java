package JavaFundamentals;

public class equalComparision {

    //In Java, the == operator compares references when used with objects,
    // meaning it checks whether two variables point to the same memory location.
    // However, the equals() method compares the actual contents or values of objects.
    // For primitive types, == compares values directly. Many classes such as String
    // and Integer override the equals() method to perform value-based comparisons.

    public static void main(String[] args) {
        String a = "Java";
        String b = new String("Java");

        System.out.println(a == b); // false
        System.out.println(a.equals(b)); // true
    }


}
