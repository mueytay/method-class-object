import java.util.Arrays;

public class Main {
    public static void main(String[] args) {


        Product item1 = new Product(1, "осцилограф", 3000, "электроника");
        Product item2 = new Product(2, "осцилограф", 2000, "электроника");
        Product item3 = new Product(3, "раковина", 5000, "сантехника");
        Product item4 = new Product(3, "раковина", 5000, "сантехника");
        Product item5 = new Product(5, "джинсы", 2500, "одежда");
        System.out.println(item1);
        System.out.println(item2);
        System.out.println(item3);
        System.out.println(item4);
        System.out.println(item5);
        System.out.println(item1.equals(item2));
        System.out.println(item2.equals(item3));
        System.out.println(item3.equals(item4));
        System.out.println(item4.equals(item5));
        Product[] basket1 = {item1};
        Product[] basket2 = {item2};
        Product[] basket3 = {item3};
        Product[] basket4 = {item4};
        Product[] basket5 = {item5};
        Order order1 = new Order("Петров", basket1);
        Order order2 = new Order("Петров", basket2);
        Order order3 = new Order("Сидоров", basket3);
        Order order4 = new Order("Сидоров", basket4);
        Order order5 = new Order("Ярмилов", basket5);
        System.out.println(order1);
        System.out.println(order2);
        System.out.println(order3);
        System.out.println(order4);
        System.out.println(order5);
        System.out.println(order1.equals(order2));
        System.out.println(order2.equals(order3));
        System.out.println(order3.equals(order4));
        System.out.println(order4.equals(order5));
    }

}