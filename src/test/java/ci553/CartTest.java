package ci553.happyshop;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CartTest {

    @Test
    void addItem_increasesCartSize() {
        Cart cart = new Cart();
        Product apple = new Product("Apple", 1.0);
        CartItem item = new CartItem(apple, 2);

        cart.addItem(item);

        assertEquals(1, cart.getItems().size());
    }

    @Test
    void addDuplicateProduct_mergesQuantity() {
        Cart cart = new Cart();
        Product apple = new Product("Apple", 1.0);

        cart.addItem(new CartItem(apple, 2));
        cart.addItem(new CartItem(apple, 3));

        assertEquals(1, cart.getItems().size());
        assertEquals(5, cart.getItems().get(0).getQuantity());
    }

    @Test
    void calculateTotal_returnsCorrectValue() {
        Cart cart = new Cart();
        cart.addItem(new CartItem(new Product("Apple", 1.0), 3));   // 3.0
        cart.addItem(new CartItem(new Product("Banana", 2.0), 2));  // 4.0

        assertEquals(7.0, cart.calculateTotal());
    }
}
