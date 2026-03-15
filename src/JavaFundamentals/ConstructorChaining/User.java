package JavaFundamentals.ConstructorChaining;

public class User {

    String name;
    String email;
    String no;

    User(){
        this("Kritika");
        System.out.println("Default Constructor");
    }

    User(String name){
        this(name,"Kritikamalviya@gmail.com");
        System.out.println("Name constructor called");
    }

    User(String name, String email){
        this(name,email,"99999999");
        System.out.println("Constructor with name and email called");
    }

    User(String name, String email, String no){
        this.name = name;
        this.email = email;
        this.no = no;
        System.out.println("full constructor called");
    }

}
