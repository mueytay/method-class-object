import java.util.Arrays;
import java.util.Objects;

public class Order {
    public Order(String customer,   Product[] Products) {
        this.customer = customer;
        this.basket = Products;
    }

    public String customer;
     public Product[] basket;

    @Override
    public String toString() {
        return "Заказчик = " + this.customer + " , товары = " + Arrays.toString(basket) + "]";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass())
            return false;
        Order order = (Order) o;
        return Objects.equals(customer, order.customer) && Arrays.equals(basket,order.basket);

    }
}
