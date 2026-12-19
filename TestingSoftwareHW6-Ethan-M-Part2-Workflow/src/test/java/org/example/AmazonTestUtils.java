package org.example;

import org.example.Amazon.Amazon;
import org.example.Amazon.Cost.ItemType;
import org.example.Amazon.Item;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class AmazonTestUtils {
    public static List<Item> addItems(Amazon amazon,Item... items){
        for(Item i:items){
            amazon.addToCart(i);
        }
        return Arrays.stream(items).toList();
    };
    public static Item createOther(int quantity,double price){
        return new Item(ItemType.OTHER,"",quantity,price);
    }
    public static Item createDevice(int quantity,double price){
        return new Item(ItemType.ELECTRONIC,"",quantity,price);
    }
    public static Boolean itemEquals(Item i1,Item i2){
        return i1.getName().equals(i2.getName()) && i1.getType()==i2.getType() && i1.getQuantity()==i2.getQuantity() && i1.getPricePerUnit()==i2.getPricePerUnit();
    }
}
