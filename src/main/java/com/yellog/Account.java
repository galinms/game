package com.yellog;

import java.util.List;

public class Account {

    public static double money = 100000;

    public static int ups = 1;

    private static final int maxUpgrade = 25;

    public static final List<Upgrade> upgrades = List.of(
            new Upgrade(0, 10),
            new Upgrade(1, 1000)
    );

    public static void click() {
        money += upgrades.get(0).stoke;
    }

    public static void update() {
        for (int i = ups-1; i > 0; i--) {
            upgrades.get(i-1).stoke += upgrades.get(i).stoke;
        }
    }

    public static class Upgrade {

        public final int tier;
        public final double basicPrice;
        public double price;
        public int purchased = 0;

        public double stoke = 0;

        public Upgrade(int tier, double basicPrice) {
            this.tier = tier;
            this.basicPrice = basicPrice;
            this.price = basicPrice;

            if (tier == 0) this.stoke = this.purchased = 1;
        }

        public void purchase() {
            if (this.purchased < maxUpgrade && money >= price) {
                this.purchased++;
                this.stoke += 1;
                money -= price;
                this.price = Math.floor(this.price*1.2d);

                if (purchased == maxUpgrade && ups < upgrades.size()) ups++;

            }
        }

        public String getPrice() {
            if (purchased < maxUpgrade) return String.format("%.0f", price);
            return "max";
        }

        @Override
        public String toString() {
            return tier + ": " + String.format("%.0f", stoke) + "\nprice: " + getPrice();
        }
    }

}
