package org.example;

import org.example.Amazon.Amazon;
import org.example.Amazon.Cost.*;
import org.example.Amazon.Database;
import org.example.Amazon.Item;
import org.example.Amazon.ShoppingCartAdaptor;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.example.AmazonTestUtils.*;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.mock;

public class AmazonIntegrationTest {
    @BeforeEach
    public void setup(){
        Database db = new Database();
        db.resetDatabase();
        db.close();
    }

    @Test
    @DisplayName("Structural Testing")

    public void addCartTest(){
        Database db = new Database();
        ShoppingCartAdaptor cart = new ShoppingCartAdaptor(db);
        List<PriceRule> rules = List.of(new RegularCost());
        Amazon amazon = new Amazon(cart, rules);

        Item a = new Item(ItemType.OTHER,"a",1,5);
        amazon.addToCart(a);
        Item b = new Item(ItemType.ELECTRONIC,"b",5,1);
        amazon.addToCart(b);
        Item c = new Item(ItemType.OTHER,"c",0,1);
        amazon.addToCart(c);
        Item d = new Item(ItemType.OTHER,"d",1,0);
        amazon.addToCart(d);
        Item a2 = new Item(ItemType.ELECTRONIC,"a",5,5);
        amazon.addToCart(a2);
        Item a3 = new Item(ItemType.ELECTRONIC,"a",-5,5);
        amazon.addToCart(a3);
        Item a4 = new Item(ItemType.ELECTRONIC,"a",5,-5);
        amazon.addToCart(a4);

        //assertEquals(7,cart.numberOfItems());
        List<Item> cartItems = cart.getItems();
        assertEquals(7,cartItems.size());

        List<Item> items = List.of(a,b,c,d,a2,a3,a4);
        for(int i = 0;i < 7;i++ ) {
            assertTrue(itemEquals(items.get(i),cartItems.get(i)));
        }
        db.close();
    }

    @Test
    @DisplayName("Structural Testing")

    public void purchaseRegTest(){
        Database db = new Database();
        ShoppingCartAdaptor cart = new ShoppingCartAdaptor(db);
        List<PriceRule> rules = List.of(new RegularCost());
        Amazon amazon = new Amazon(cart, rules);

        assertEquals(0,amazon.calculate());

        List<Item> items = addItems(amazon,createOther(1,2),createDevice(2,1.5),createOther(3,4),createOther(0,5),createDevice(5,0));

        assertEquals(17,amazon.calculate());

        db.close();
    }

    @Test
    @DisplayName("Structural Testing")

    public void purchaseRegNegTest(){
        Database db = new Database();
        ShoppingCartAdaptor cart = new ShoppingCartAdaptor(db);
        List<PriceRule> rules = List.of(new RegularCost());
        Amazon amazon = new Amazon(cart, rules);

        addItems(amazon,createOther(1,-2),createDevice(-2,1.5),createOther(3,4));

        assertEquals(7,amazon.calculate());

        db.close();
    }

@Test
@DisplayName("Structural Testing")

public void purchaseDeliveryTest(){
    Database db = new Database();
    ShoppingCartAdaptor cart = new ShoppingCartAdaptor(db);
    List<PriceRule> rules = List.of(new DeliveryPrice());
    Amazon amazon = new Amazon(cart, rules);

    assertEquals(0,amazon.calculate());

    addItems(amazon,createOther(1,2));
    assertEquals(5,amazon.calculate());

    addItems(amazon,createDevice(2,1.5),createOther(0,5));
    assertEquals(5,amazon.calculate());

    addItems(amazon,createOther(5,0));
    assertEquals(12.5,amazon.calculate());

    addItems(amazon,createDevice(-1,-1),createDevice(100,12.5),createOther(10,20.354),createOther(0,0),createOther(10,10),createDevice(-10,-10));
    assertEquals(12.5,amazon.calculate());

    addItems(amazon,createDevice(3,3));
    assertEquals(20,amazon.calculate());

    db.resetDatabase();
    assertEquals(0,amazon.calculate());

    db.close();
}

    @Test
    @DisplayName("Structural Testing")

    public void purchaseDevicesTest(){
        Database db = new Database();
        ShoppingCartAdaptor cart = new ShoppingCartAdaptor(db);
        List<PriceRule> rules = List.of(new ExtraCostForElectronics());
        Amazon amazon = new Amazon(cart, rules);

        assertEquals(0,amazon.calculate());

        addItems(amazon,createOther(0,5),createOther(5,0),createOther(-1,-1));
        assertEquals(0,amazon.calculate());

        addItems(amazon,createDevice(5,5));
        assertEquals(7.5,amazon.calculate());

        db.close();
    }

    @Test
    @DisplayName("Structural Testing")

    public void purchaseMultTest(){
        Database db = new Database();
        ShoppingCartAdaptor cart = new ShoppingCartAdaptor(db);
        List<PriceRule> rules = List.of(new ExtraCostForElectronics(),new DeliveryPrice(),new RegularCost());
        Amazon amazon = new Amazon(cart, rules);

        assertEquals(0,amazon.calculate());

        addItems(amazon,createOther(0,0));
        assertEquals(5,amazon.calculate());
        addItems(amazon,createOther(5,5));
        assertEquals(30,amazon.calculate());
        addItems(amazon,createDevice(1,0.5));
        assertEquals(38,amazon.calculate());

        db.close();
    }
}
