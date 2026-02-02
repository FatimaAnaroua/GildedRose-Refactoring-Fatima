package com.gildedrose;

import com.gildedrose.interf.IUpdaterForItem;

public class GildedRose {
    private final Item[] items;

    private final IUpdaterForItem updater ;

    public GildedRose(Item[] items, IUpdaterForItem formatter) {
        this.items = items;
        this.updater = formatter!=null ? formatter : new UpdaterForItem();
    }

    public GildedRose(Item[] items) {
      this(items,  null);
    }



    public void updateQuality() {
        updater.update(items);
    }
}
