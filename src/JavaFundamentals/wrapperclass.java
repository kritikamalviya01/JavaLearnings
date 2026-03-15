package JavaFundamentals;

import java.util.ArrayList;
import java.util.List;

public class wrapperclass {

    // Why we have wrapper class in Java
    // What is Auto Boxing and Unboxing

    //Wrapper class was introduce in java 5 for making primitive data type to objects
    // which can be used in Collections and generic and wrapper class also provide
    // methods on object unlike primitive

    // Primitive was introduce for memory and performance optimizations

    // We have something called Integer caching in java for -18 to 127 value

    // Lets look and example of Wrapper class



    public static void main(String[] args) {

        Integer a = 127; // this is Wrapper object and we are internally converting this primitive value
        // to Integer wrapper objects means its wrapping int primitive to object that is internally happening
        // by AutoBoxing

       Integer b = 127;
       Integer c = 128;
       Integer d = 128;

       // This is because of Integer Caching Concept in Java use for better performance
        System.out.println(a==b);  // True

        // Here instead of using the same reference java created new object
        System.out.println(c==d);  // False

        //Java caches Integer objects between -128 and 127.

        // Here we are checking the content of object and not the object reference
        System.out.println(c.equals(d)); //True

        Integer value = 10;
        Integer val = Integer.valueOf(12);

        int e = value; // unboxing  Wrapper into int

        // using wrapper class primitve can behave like objects


        // Wrappers are used in Collections as primitive are not allowed

    //    List<int> list = new ArrayList<>(); // Error -> Typed Argument cannot be primitive

        List<Integer> list1 = new ArrayList<>();

        System.out.println(Math.max(10,20)); //  Java also supports static methods and primitive operations that don't require objects.

        // Utility Methods of Wrapper class

        Integer sample = 20;

        // Coversting integer to String
        String exp = Integer.toString(10);

        // Converting String to Int
        int A = Integer.parseInt("100");
        System.out.println(A);

        // Unboxing Null Value
        Integer unbox = null; // Objects can be null
//        int unboxNull = unbox; // objects cannot be null and we can never unbox null it will give null pointer exception

//        System.out.println(unboxNull);



    }
}
