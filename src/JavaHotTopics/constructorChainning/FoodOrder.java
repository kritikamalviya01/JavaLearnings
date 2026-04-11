package JavaHotTopics.constructorChainning;

public class FoodOrder {

    String name;
    int orderId;

    FoodOrder(){
        this("Kritika");
        System.out.println("Default Order");
    }

    FoodOrder(String name){
        this(name,101);
        System.out.println("Order with name");
    }

    FoodOrder(String name, int orderId){
        this.name = name;
        this.orderId = orderId;

        System.out.println("Order with Name and orderId");
    }
}
