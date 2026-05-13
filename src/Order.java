import java.util.Arrays;
import java.util.Objects;

public class Order {
    public String customer;
    public Product[] basket;

    public Order(String customer, Product[] Products) {
        this.customer = customer;
        this.basket = Products;
    }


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
        if (basket == null && order.basket == null) {
            return true;
        }
        if (basket == null || order.basket == null) {
            return false;
        }
        if (basket.length != order.basket.length) {
            return false;
        }
        for (int i = 0; i < basket.length; i++) {
            if (basket[i] == null && order.basket[i] == null) {
                continue;
            } else if (basket[i] == null || order.basket[i] == null) {
                return false;
            }
            if (!basket[i].equals(order.basket[i])) {
                return false;
            }
        }

        return Objects.equals(customer, order.customer);
    }

}

