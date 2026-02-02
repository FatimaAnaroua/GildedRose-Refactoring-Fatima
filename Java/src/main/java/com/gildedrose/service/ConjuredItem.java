package com.gildedrose.service;

import com.gildedrose.Item;
import com.gildedrose.interf.IMiseAjour;

public class ConjuredItem implements IMiseAjour {


    @Override
    public boolean canHandle(Item item) {
        return item.name.startsWith("Conjured");
    }


    @Override
    public void update(Item item) {

        if (item.quality > 0) {
            item.quality = item.quality - 2;
        }
        item.sellIn = item.sellIn - 1;
        if (item.sellIn < 0) {
            if (item.quality > 0) {
                item.quality = item.quality - 2;
            }
        }
        if (item.quality < 0) {
            item.quality = 0;
        }



    }
}
