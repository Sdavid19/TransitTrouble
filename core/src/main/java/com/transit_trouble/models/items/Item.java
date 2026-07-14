package com.transit_trouble.models.items;

public abstract class Item {
    private final int price;
    private final String name;
    private final ItemType type;

    public Item(int price, String name, ItemType type){
        this.name = name;
        this.price = price;
        this.type = type;
    }

    public int getPrice(){
        return this.price;
    }

    public String getName(){
        return this.name;
    }
    public ItemType getType(){
        return this.type;
    }
}
