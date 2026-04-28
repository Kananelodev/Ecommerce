package za.co.kani;

public class User extends Cart {
    private String name;
    private String email;
    private String password;
    private String paymentMethod;
    private Cart cart;

    public User(String name, String email, String password) {
        this.name = name;
        this.email = email;
        this.password = password;
        this.cart = new Cart();
    }

    public Cart getCart() { return cart; }
    public String getName() { return name; }


}
