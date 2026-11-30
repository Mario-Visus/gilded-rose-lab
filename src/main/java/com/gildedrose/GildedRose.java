package com.gildedrose;

class GildedRose {
    private static final String AGED_BRIE = "Aged Brie";
    private static final String BACKSTAGE = "Backstage passes to a TAFKAL80ETC concert";
    private static final String SULFURAS = "Sulfuras, Hand of Ragnaros";

    Item[] items;

    public GildedRose(Item[] items) {
        this.items = items;
    }

    public void updateQuality() {
        for (Item item : items) {
            switch (item.name) {
                case SULFURAS:
                    break;

                case AGED_BRIE:
                    increaseQuality(item);
                    item.sellIn--;
                    if (item.sellIn < 0) increaseQuality(item);
                    break;

                case BACKSTAGE:
                    increaseQuality(item);
                    if (item.sellIn <= 10) increaseQuality(item);
                    if (item.sellIn <= 5) increaseQuality(item);
                    item.sellIn--;
                    if (item.sellIn < 0) item.quality = 0;
                    break;

                default:
                    decreaseQuality(item);
                    item.sellIn--;
                    if (item.sellIn < 0) decreaseQuality(item);
                    break;
            }
        }
    }

    private void increaseQuality(Item item) {
        if (item.quality < 50) item.quality++;
    }

    private void decreaseQuality(Item item) {
        if (item.quality > 0) item.quality--;
    }
}
