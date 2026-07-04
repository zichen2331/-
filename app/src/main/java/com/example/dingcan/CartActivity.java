package com.example.dingcan;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.dingcan.adapter.CartAdapter;
import com.example.dingcan.model.CartItem;

import java.util.List;

public class CartActivity extends AppCompatActivity implements CartAdapter.OnCartChangedListener {

    private CartAdapter cartAdapter;
    private TextView tvTotalPrice, tvDeliveryFee;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cart);

        initViews();
        initCartList();
        setupBottomNav();
    }

    private void initViews() {
        tvTotalPrice = findViewById(R.id.tv_total_price);
        tvDeliveryFee = findViewById(R.id.tv_delivery_fee);

        TextView btnClear = findViewById(R.id.btn_clear);
        btnClear.setOnClickListener(v -> {
            CartManager.getInstance().clearCart();
            refreshCart();
        });

        Button btnCheckout = findViewById(R.id.btn_checkout);
        btnCheckout.setOnClickListener(v -> {
            if (CartManager.getInstance().getTotalCount() > 0) {
                Intent intent = new Intent(this, CheckoutActivity.class);
                startActivity(intent);
            }
        });
    }

    private void initCartList() {
        RecyclerView recyclerView = findViewById(R.id.recyclerView_cart);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        List<CartItem> cartItems = CartManager.getInstance().getCartItems();
        cartAdapter = new CartAdapter(this, cartItems, this);
        recyclerView.setAdapter(cartAdapter);
        updateTotalPrice();
    }

    private void refreshCart() {
        cartAdapter.updateData(CartManager.getInstance().getCartItems());
        updateTotalPrice();
    }

    private void updateTotalPrice() {
        double total = CartManager.getInstance().getTotalPrice();
        tvTotalPrice.setText("￥" + (int) total);
    }

    @Override
    public void onCartChanged() {
        refreshCart();
    }

    private void setupBottomNav() {
        LinearLayout navHome = findViewById(R.id.nav_home);
        LinearLayout navUser = findViewById(R.id.nav_user);

        navHome.setOnClickListener(v -> startActivity(new Intent(this, MainActivity.class)));
        navUser.setOnClickListener(v -> startActivity(new Intent(this, UserActivity.class)));
    }

    @Override
    protected void onResume() {
        super.onResume();
        refreshCart();
    }
}
