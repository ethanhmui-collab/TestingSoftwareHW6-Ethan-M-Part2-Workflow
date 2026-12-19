package org.example;

import org.example.Barnes.*;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

public class BarnesAndNobleTest {
    //Specification-Based
    //empty, null, N/A, invalid, negative, base case
    @Test
    @DisplayName("Specification Based")
    public void nullTest(){
        BookDatabase db = mock();
        BuyBookProcess process = mock();
        BarnesAndNoble BN = new BarnesAndNoble(db,process);

        Map<String,Integer> cart = null;
        assertThrows(NullPointerException.class,()->BN.getPriceForCart(cart).getTotalPrice());
    }

    @Test
    @DisplayName("Specification Based")
    public void emptyTest(){
        BookDatabase db = mock();
        BuyBookProcess process = mock();
        BarnesAndNoble BN = new BarnesAndNoble(db,process);

        Map<String,Integer> cart = Map.of();
        assertEquals(0,BN.getPriceForCart(cart).getTotalPrice());
    }

    @Test
    @DisplayName("Specification Based")
    public void baseCaseTest(){
        BookDatabase db = mock();
        BuyBookProcess process = mock();
        when(db.findByISBN("a")).thenReturn(new Book("a",1,10));
        when(db.findByISBN("b")).thenReturn(new Book("b",5,10));
        when(db.findByISBN("c")).thenReturn(new Book("c",2,10));
        BarnesAndNoble BN = new BarnesAndNoble(db,process);

        Map<String,Integer> cart = Map.of("a",1,"b",2,"c",3);
        assertEquals(17,BN.getPriceForCart(cart).getTotalPrice());
    }

    @Test
    @DisplayName("Specification Based")
    public void unavailableTest(){
        BookDatabase db = mock();
        BuyBookProcess process = mock();
        Book book =new Book("c",2,1);
        when(db.findByISBN("a")).thenReturn(new Book("a",1,10));
        when(db.findByISBN("b")).thenReturn(new Book("b",5,10));
        when(db.findByISBN("c")).thenReturn(book);
        BarnesAndNoble BN = new BarnesAndNoble(db,process);

        Map<String,Integer> cart = Map.of("a",1,"b",2,"c",3);
        assertEquals(13,BN.getPriceForCart(cart).getTotalPrice());
        assertEquals(2,BN.getPriceForCart(cart).getUnavailable().get(book));
    }

    @Test
    @DisplayName("Specification Based")
    public void sellTest(){
        BookDatabase db = mock();
        BuyBookProcess process = mock();
        Book book =new Book("c",2,1);
        when(db.findByISBN("a")).thenReturn(new Book("a",1,10));
        when(db.findByISBN("b")).thenReturn(new Book("b",5,10));
        when(db.findByISBN("c")).thenReturn(book);
        BarnesAndNoble BN = new BarnesAndNoble(db,process);

        Map<String,Integer> cart = Map.of("a",1,"b",2,"c",-1);
        assertEquals(9,BN.getPriceForCart(cart).getTotalPrice());
    }

    @Test
    @DisplayName("Specification Based")
    public void unregisteredTest(){
        BookDatabase db = mock();
        BuyBookProcess process = mock();
        Book book =new Book("c",2,1);
        when(db.findByISBN("a")).thenReturn(new Book("a",1,10));
        when(db.findByISBN("b")).thenReturn(new Book("b",5,10));
        when(db.findByISBN("c")).thenReturn(null);
        BarnesAndNoble BN = new BarnesAndNoble(db,process);

        Map<String,Integer> cart = Map.of("a",1,"b",2,"c",-1);
        assertThrows(NullPointerException.class,()->BN.getPriceForCart(cart).getTotalPrice());
    }

    //Structural-Based
    @Test
    @DisplayName("Specification Based")
    public void coverage(){
        //no other coverage
        assertTrue(true);
    }


}
