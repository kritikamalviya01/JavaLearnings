package JavaFundamentals;

public class StringPool {

//    The String Constant Pool (SCP) is a special memory area inside
//    the JVM where unique String literals are stored.

//    Avoid duplicate String objects
//    Save memory
//    Improve performance


    // They both point to same object reference
    String s1 = "Java";
    String s2 = "Java";

//    The intern() method moves a string to the String Pool.

    public static void main(String[] args) {
        String s1 = "Java";
        String s2 = "Java";
        String s3 = new String("Java");

        System.out.println(s1 == s2); //True
        System.out.println(s1 == s3);  // False
        System.out.println(s1.equals(s3));  // True
    }
}
