package com.gildedrose.service;

import com.gildedrose.Item;
import com.gildedrose.interf.IMiseAjour;

public class SulfurasItem implements IMiseAjour {

    @Override
    public boolean canHandle(Item item) {
        return item.name.equals("Sulfuras, Hand of Ragnaros");
    }


    @Override
    public void update(Item item) {
        // Sulfuras items do not change in quality or sellIn

    }
}
