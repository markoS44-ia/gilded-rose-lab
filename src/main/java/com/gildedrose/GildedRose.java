package com.gildedrose;

class GildedRose {
    Item[] items;

    
    public GildedRose(Item[] items) {
        this.items = items;
    }

    public void equalsBrie(Item item) {
        if (item.name.equals("Aged Brie")) {
            if(item.sellIn >= 0){
                item.quality = + 1;
            } else {
                item.quality = +2;
            }
        }
    }

    public void equalsBackstage(Item item) {
        if (item.name.equals("Backstage passes to a TAFKAL80ETC concert")) {
            if(item.sellIn > 10){
               item.quality = + 1; 
            }
            else if(item.sellIn <= 10 && item.sellIn > 5){
                item.quality = + 2;
            } else if (item.sellIn <= 5 && item.sellIn >= 0){
                item.quality = + 3;
            } else {
                item.quality = 0;

            }
        }
    }

    public void equalSulfuras(Item item) {
        if (item.name.equals("Sulfuras, Hand of Ragnaros")) {
            item.quality = 80;
        }
    }

    public void equalsNormal(Item item) {
        if (item.name.equals("Aged Brie")) {
            if(item.sellIn >= 0){
                item.quality = + 1;
            } else {
                item.quality = +2;
            }
        }
    }




    public void updateQuality() {
        for (int i = 0; i < items.length; i++) {
            if (!items[i].name.equals("Aged Brie")
                    && !items[i].name.equals("Backstage passes to a TAFKAL80ETC concert")) {
                if (items[i].quality > 0) {
                    if (!items[i].name.equals("Sulfuras, Hand of Ragnaros")) {
                        items[i].quality = items[i].quality - 2;
                    }
                }
            } else {
                if (items[i].quality < 50) {
                    items[i].quality = items[i].quality + 1;//error

                    if (items[i].name.equals("Backstage passes to a TAFKAL80ETC concert")) {
                        if (items[i].sellIn < 11) {
                            if (items[i].quality < 50) {
                                items[i].quality = items[i].quality - 2;
                            }
                        }

                        if (items[i].sellIn < 6) {
                            if (items[i].quality < 50) {
                                items[i].quality = items[i].quality - 2;
                            }
                        }
                    }
                }
            }

            if (!items[i].name.equals("Sulfuras, Hand of Ragnaros")) {
                items[i].sellIn = items[i].sellIn - 1;
            }

            if (items[i].sellIn < 0) {
                if (!items[i].name.equals("Aged Brie")) {
                    if (!items[i].name.equals("Backstage passes to a TAFKAL80ETC concert")) {
                        if (items[i].quality > 0) {
                            if (!items[i].name.equals("Sulfuras, Hand of Ragnaros")) {
                                items[i].quality = items[i].quality - 1;
                            }
                        }
                    } else {
                        items[i].quality = items[i].quality - items[i].quality;
                    }
                } else {
                    if (items[i].quality < 50) {
                        items[i].quality = items[i].quality - 2;
                    }
                }
            }

        }
    }
}







