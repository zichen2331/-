package com.example.dingcan;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.dingcan.adapter.ProductAdapter;
import com.example.dingcan.model.Shop;

public class ShopDetailActivity extends AppCompatActivity implements ProductAdapter.OnCartChangedListener {

    private Shop shop;
    private TextView tvCartInfo, tvMinOrder;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_shop_detail);

        shop = (Shop) getIntent().getSerializableExtra("shop");
        if (shop == null) {
            finish();
            return;
        }

        initViews();
        initProductList();
        updateCartBar();
    }

    private void initViews() {
        TextView btnBack = findViewById(R.id.btn_back);
        btnBack.setOnClickListener(v -> finish());

        TextView tvShopName = findViewById(R.id.tv_shop_name);
        tvShopName.setText(shop.getName());

        TextView tvDeliveryTime = findViewById(R.id.tv_delivery_time);
        tvDeliveryTime.setText("配送约" + shop.getDeliveryTime().replace("配送约", ""));

        TextView tvAnnouncement = findViewById(R.id.tv_announcement);
        tvAnnouncement.setText("公告：下单后" + shop.getDeliveryTime().replace("配送约", "") + "送达！请耐心等候");

        ImageView ivShopImage = findViewById(R.id.iv_shop_image);
        ivShopImage.setImageResource(shop.getImageResId());

        tvCartInfo = findViewById(R.id.tv_cart_info);
        tvMinOrder = findViewById(R.id.tv_min_order);
        tvMinOrder.setText("￥" + (int) shop.getMinOrderPrice() + "起送");

        LinearLayout cartBar = findViewById(R.id.layout_cart_bar);
        cartBar.setOnClickListener(v -> {
            Intent intent = new Intent(this, CartActivity.class);
            startActivity(intent);
        });
    }

    private void initProductList() {
        RecyclerView recyclerView = findViewById(R.id.recyclerView_products);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        ProductAdapter adapter = new ProductAdapter(this, shop.getProducts(), this);
        recyclerView.setAdapter(adapter);
    }

    private void updateCartBar() {
        int count = CartManager.getInstance().getTotalCount();
        double total = CartManager.getInstance().getTotalPrice();
        if (count == 0) {
            tvCartInfo.setText("未选购商品");
        } else {
            tvCartInfo.setText("￥" + (int) total + " | " + count + "件商品");
        }
    }

    @Override
    public void onCartChanged() {
        updateCartBar();
    }

    @Override
    protected void onResume() {
        super.onResume();
        updateCartBar();
    }
}
