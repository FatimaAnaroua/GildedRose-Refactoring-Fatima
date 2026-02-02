package com.gildedrose;

import com.gildedrose.interf.IMiseAjour;
import com.gildedrose.interf.IUpdaterForItem;
import com.gildedrose.service.*;

public class UpdaterForItem implements IUpdaterForItem {

    private final IMiseAjour agedBrie;
    private final IMiseAjour backstage;
    private final IMiseAjour sulfuras;
    private final IMiseAjour conjured;
    private final IMiseAjour normal;

    public UpdaterForItem() {
        this(
            new AgeBreItem(),
            new BackstagePassItem(),
            new SulfurasItem(),
            new ConjuredItem(),
            new NormalItem()
        );
    }

    public UpdaterForItem(
        IMiseAjour agedBrie,
        IMiseAjour backstage,
        IMiseAjour sulfuras,
        IMiseAjour conjured,
        IMiseAjour normal
    ) {
        this.agedBrie = agedBrie;
        this.backstage = backstage;
        this.sulfuras = sulfuras;
        this.conjured = conjured;
        this.normal = normal;
    }

    @Override
    public void update(Item[] items) {
        for (Item item : items) {
            updateItem(item);
        }
    }


    private void updateItem(Item item) {

        if (agedBrie.canHandle(item)) {
            agedBrie.update(item);
            return;
        }

        if (backstage.canHandle(item)) {
            backstage.update(item);
            return;
        }

        if (sulfuras.canHandle(item)) {
            sulfuras.update(item);
            return;
        }

        if (conjured.canHandle(item)) {
            conjured.update(item);
            return;
        }

        normal.update(item);
    }
}
