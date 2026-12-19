package org.example;

import org.example.Amazon.Amazon;
import org.example.Amazon.Cost.DeliveryPrice;
import org.example.Amazon.Cost.ItemType;
import org.example.Amazon.Cost.PriceRule;
import org.example.Amazon.Cost.RegularCost;
import org.example.Amazon.Item;
import org.example.Amazon.ShoppingCartAdaptor;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.List;

import static org.example.AmazonTestUtils.createOther;
import static org.mockito.Mockito.mock;

public class AmazonUnitTest {
    @Test
    @DisplayName("Specification Testing")
    public void nullTest(){

        List<PriceRule> rules = List.of(new DeliveryPrice());
        ShoppingCartAdaptor cart = mock();
        Item item = mock();
        Amazon nullCart = new Amazon(null,rules);
        Amazon nullRules = new Amazon(cart,null);

        Assertions.assertThrows(NullPointerException.class, ()->nullCart.addToCart(item));
        Assertions.assertThrows(NullPointerException.class, nullRules::calculate);
        Assertions.assertThrows(NullPointerException.class, nullCart::calculate);
    }

    @Test
    @DisplayName("Specification Testing")
    public void emptyRulesTest(){
        List<PriceRule> rules = new ArrayList<>();
        ShoppingCartAdaptor cart = mock();
        Item item = mock();
        Amazon amazon = new Amazon(cart,rules);

        Assertions.assertEquals(0,amazon.calculate());
    }
}
