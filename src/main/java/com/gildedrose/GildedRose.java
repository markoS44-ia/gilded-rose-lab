package com.gildedrose;

class GildedRose {
    
    private static final int MAX_QUALITY = 50;
    private static final int BACKSTAGE_TIER_1 = 11;
    private static final int BACKSTAGE_TIER_2 = 6;

    private static final String AGED_BRIE = "Aged Brie";
    private static final String LEGENDARY = "Sulfuras, Hand of Ragnaros";
    private static final String BACKSTAGE_PASS = "Backstage passes to a TAFKAL80ETC concert";
    private static final String CONJURED = "Conjured";

    Item[] items;

    public GildedRose(Item[] items) {
        this.items = items;
    }

    public void updateQuality() {
        for (int i = 0; i < items.length; i++) {
            Item item = items[i];

            if (isLegendary(item)) {
                continue;
            }

            updateQualityBeforeSellDate(item);

            item.sellIn--;

            if (isExpired(item)) {
                updateQualityAfterSellDate(item);
            }
        }
    }

    private void updateQualityBeforeSellDate(Item item) {
        if (isAgedBrie(item)) {
            increaseQuality(item, 1);
        } else if (isBackstagePass(item)) {
            if (item.sellIn < BACKSTAGE_TIER_2) {
                increaseQuality(item, 3);
            } else if (item.sellIn < BACKSTAGE_TIER_1) {
                increaseQuality(item, 2);
            } else {
                increaseQuality(item, 1);
            }
        } else if (isConjured(item)) {
            decreaseQuality(item, 2);
        } else {
            decreaseQuality(item, 1);
        }
    }

    private void updateQualityAfterSellDate(Item item) {
        if (isAgedBrie(item)) {
            increaseQuality(item, 1);
        } else if (isBackstagePass(item)) {
            item.quality = 0;
        } else if (isConjured(item)) {
            decreaseQuality(item, 2);
        } else {
            decreaseQuality(item, 1);
        }
    }

    private void increaseQuality(Item item, int amount) {
        item.quality = Math.min(MAX_QUALITY, item.quality + amount);
    }

    private void decreaseQuality(Item item, int amount) {
        item.quality = Math.max(0, item.quality - amount);
    }

    private boolean isLegendary(Item item) {
        return item.name.equals(LEGENDARY);
    }

    private boolean isAgedBrie(Item item) {
        return item.name.equals(AGED_BRIE);
    }

    private boolean isBackstagePass(Item item) {
        return item.name.equals(BACKSTAGE_PASS);
    }

    private boolean isConjured(Item item) {
        return item.name.startsWith(CONJURED);
    }

    private boolean isExpired(Item item) {
        return item.sellIn < 0;
    }
}