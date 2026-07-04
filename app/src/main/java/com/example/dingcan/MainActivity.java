package com.example.dingcan;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;

import com.example.dingcan.adapter.BannerAdapter;
import com.example.dingcan.adapter.ShopAdapter;
import com.example.dingcan.model.Shop;

import java.util.List;

public class MainActivity extends AppCompatActivity {

    private ViewPager2 viewPagerBanner;
    private RecyclerView recyclerViewShops;
    private Handler handler = new Handler(Looper.getMainLooper());
    private Runnable bannerRunnable;
    private int currentBannerPosition = 50;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        initBanner();
        initShopList();
        setupBottomNav();
    }

    private void initBanner() {
        viewPagerBanner = findViewById(R.id.viewPager_banner);
        int[] bannerImages = DataProvider.getBannerImages();
        BannerAdapter bannerAdapter = new BannerAdapter(bannerImages);
        viewPagerBanner.setAdapter(bannerAdapter);
        viewPagerBanner.setCurrentItem(currentBannerPosition, false);

        bannerRunnable = new Runnable() {
            @Override
            public void run() {
                currentBannerPosition++;
                viewPagerBanner.setCurrentItem(currentBannerPosition, true);
                handler.postDelayed(this, 3000);
            }
        };
        handler.postDelayed(bannerRunnable, 3000);
    }

    private void initShopList() {
        recyclerViewShops = findViewById(R.id.recyclerView_shops);
        recyclerViewShops.setLayoutManager(new LinearLayoutManager(this));
        List<Shop> shops = DataProvider.getShops();
        ShopAdapter shopAdapter = new ShopAdapter(this, shops);
        recyclerViewShops.setAdapter(shopAdapter);
    }

    private void setupBottomNav() {
        LinearLayout navCart = findViewById(R.id.nav_cart);
        LinearLayout navUser = findViewById(R.id.nav_user);
        ImageView ivHome = findViewById(R.id.iv_home);
        ImageView ivCart = findViewById(R.id.iv_cart);
        ImageView ivUser = findViewById(R.id.iv_user);
        TextView tvHome = findViewById(R.id.tv_home);
        TextView tvCart = findViewById(R.id.tv_cart);
        TextView tvUser = findViewById(R.id.tv_user);

        tvHome.setTextColor(0xFF2196F3);
        ivHome.setColorFilter(0xFF2196F3);
        tvCart.setTextColor(0xFF999999);
        tvUser.setTextColor(0xFF999999);

        navCart.setOnClickListener(v -> startActivity(new Intent(this, CartActivity.class)));
        navUser.setOnClickListener(v -> startActivity(new Intent(this, UserActivity.class)));
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        handler.removeCallbacks(bannerRunnable);
    }
}
