package hust.soict.it1.test.cart;

import hust.soict.it1.aims.cart.Cart;
import hust.soict.it1.aims.disc.DigitalVideoDisc;

public class CartTest {
    public static void main(String[] args) {
        DigitalVideoDisc dvd1 = new DigitalVideoDisc("The Lion King", "Animation",
                                    "Roger Allers", 87, 19.95f);
        DigitalVideoDisc dvd2 = new DigitalVideoDisc("Star Wars", "Science Fiction",
                                    "George Lucas", 124, 24.95f);
        DigitalVideoDisc dvd3 = new DigitalVideoDisc("Aladdin", "Animation",
                                    "John Musker", 90, 18.99f);

        DigitalVideoDisc[] dvdList = {dvd1, dvd2, dvd3};
        Cart cart = new Cart();
        cart.addDigitalVideoDisc(dvdList);

        cart.print();

        cart.searchById(3);
        cart.searchByTitle("The Lion King");
        cart.searchByTitle("The Lion King 2");
    }

}
