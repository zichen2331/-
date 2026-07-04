package com.example.dingcan;

import com.example.dingcan.model.Product;
import com.example.dingcan.model.Shop;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class DataProvider {

    public static List<Shop> getShops() {
        List<Shop> shops = new ArrayList<>();

        shops.add(new Shop("蛋糕房", 996, 150, 5, "配送约2-5小时",
                "宜宾市蛋糕回头率第5名", R.drawable.shop_cake,
                Arrays.asList(
                        new Product("招牌丰收硕果12寸", 198, 520, "100%",
                                "水果、奶油、面包、鸡蛋", R.drawable.product_cake1),
                        new Product("玫瑰花创意蛋糕", 166, 259, "86%",
                                "玫瑰花、奶油、鸡蛋", R.drawable.product_cake2),
                        new Product("布朗熊与可妮", 99, 80, "80%",
                                "奶油、巧克力、果粒夹层", R.drawable.product_cake3)
                )));

        shops.add(new Shop("爪哇咖啡.西餐.酒吧", 17, 25, 2, "配送约30分钟",
                "进店即可送一杯拿铁咖啡", R.drawable.shop_coffee,
                Arrays.asList(
                        new Product("德克萨斯牛排2份", 66, 320, "95%",
                                "牛排、黑椒汁、蔬菜", R.drawable.product_steak),
                        new Product("拼盘+嗨杯鲜果茶", 49, 180, "90%",
                                "水果、茶叶、冰块", R.drawable.product_platter),
                        new Product("3份单人工作日特惠餐", 117, 95, "88%",
                                "米饭、荤菜、素菜、汤", R.drawable.product_meal)
                )));

        shops.add(new Shop("必胜客", 1500, 100, 0, "配送约45分钟",
                "下单即可获得一个￥5优惠券", R.drawable.shop_pizza,
                Arrays.asList(
                        new Product("超级至尊披萨(12寸)", 89, 800, "98%",
                                "培根、香肠、青椒、洋葱", R.drawable.product_pizza1),
                        new Product("新奥尔良烤鸡翅(6只)", 35, 600, "96%",
                                "鸡翅、奥尔良腌料", R.drawable.product_wings),
                        new Product("经典意式肉酱面", 42, 450, "92%",
                                "意面、肉酱、芝士", R.drawable.product_pasta)
                )));

        shops.add(new Shop("艾尚夜宵", 496, 20, 12, "配送约59分钟",
                "夜宵首选，满50减10", R.drawable.shop_night,
                Arrays.asList(
                        new Product("麻辣小龙虾(1斤)", 68, 300, "94%",
                                "小龙虾、辣椒、花椒", R.drawable.product_crayfish),
                        new Product("烤串拼盘(20串)", 45, 250, "91%",
                                "羊肉、牛肉、鸡翅", R.drawable.product_skewers),
                        new Product("冰镇啤酒(6罐)", 36, 400, "89%",
                                "啤酒、冰块", R.drawable.product_beer)
                )));

        return shops;
    }

    public static int[] getBannerImages() {
        return new int[]{
                R.drawable.banner1,
                R.drawable.banner2,
                R.drawable.banner3
        };
    }
}
