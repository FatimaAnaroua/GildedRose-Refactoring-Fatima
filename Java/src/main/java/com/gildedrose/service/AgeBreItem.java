package com.gildedrose.service;

import com.gildedrose.Item;
import com.gildedrose.interf.IMiseAjour;

public class AgeBreItem implements IMiseAjour {

    @Override
    public void update(Item item) {
        if (item.quality < 50) {
            item.quality = item.quality + 1;
        }

        item.sellIn = item.sellIn - 1;

        if (item.sellIn < 0) {
            if (item.quality < 50) {
                item.quality = item.quality + 1;
            }
        }
    }

    @Override
    public boolean canHandle(Item item) {
        return item.name.equals("Aged Brie");
    }
}

