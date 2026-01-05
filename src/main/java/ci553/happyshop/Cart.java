package ci553.happyshop;

import java.util.ArrayList;
import java.util.List;

public class Cart {

    private List<CartItem> items;

    public Cart() {
        this.items = new ArrayList<>();
    }

    public void addItem(CartItem item) {
        for (CartItem existingItem : items) {
            if (existingItem.getProduct().getName()
                    .equals(item.getProduct().getName())) {

                existingItem.setQuantity(
                        existingItem.getQuantity() + item.getQuantity()
                );
                return;
            }
        }
        items.add(item);
    }

    public void removeItem(CartItem item) {
        items.remove(item);
    }

    public List<CartItem> getItems() {
        return items;
    }
    public double calculateTotal() {
        double total = 0.0;

        for (CartItem item : items) {
            total += item.getProduct().getPrice() * item.getQuantity();
        }

        return total;
    }
}