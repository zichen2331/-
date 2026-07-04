package com.example.dingcan;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.dingcan.adapter.CheckoutAdapter;
import com.example.dingcan.model.Address;
import com.example.dingcan.model.CartItem;
import com.example.dingcan.model.Order;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class CheckoutActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_checkout);

        initViews();
        initCheckoutList();
    }

    private void initViews() {
        TextView btnBack = findViewById(R.id.btn_back);
        btnBack.setOnClickListener(v -> finish());

        // 显示收货地址
        Address defaultAddress = UserManager.getInstance().getDefaultAddress();
        if (defaultAddress != null) {
            TextView tvAddress = findViewById(R.id.tv_address);
            tvAddress.setText("收货地址：" + defaultAddress.getDetail());
        }

        Button btnPay = findViewById(R.id.btn_pay);
        btnPay.setOnClickListener(v -> {
            new AlertDialog.Builder(this)
                    .setTitle("支付")
                    .setMessage("支付完成")
                    .setPositiveButton("确定", (dialog, which) -> {
                        // 保存订单
                        saveOrder();
                        CartManager.getInstance().clearCart();
                        finish();
                    })
                    .show();
        });
    }

    private void saveOrder() {
        List<CartItem> items = CartManager.getInstance().getCartItemsSnapshot();
        double total = CartManager.getInstance().getTotalPrice();
        Address address = UserManager.getInstance().getDefaultAddress();
        String addressStr = address != null ? address.getDetail() : "未设置地址";

        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault());
        String time = sdf.format(new Date());
        String orderId = "ORD" + System.currentTimeMillis();

        Order order = new Order(orderId, items, total, 0, addressStr, time);
        UserManager.getInstance().addOrder(order);
    }

    private void initCheckoutList() {
        RecyclerView recyclerView = findViewById(R.id.recyclerView_checkout);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        List<CartItem> cartItems = CartManager.getInstance().getCartItems();
        CheckoutAdapter adapter = new CheckoutAdapter(this, cartItems);
        recyclerView.setAdapter(adapter);

        double total = CartManager.getInstance().getTotalPrice();
        TextView tvSubtotal = findViewById(R.id.tv_subtotal);
        TextView tvDeliveryFee = findViewById(R.id.tv_delivery_fee);
        TextView tvOrderTotal = findViewById(R.id.tv_order_total);

        tvSubtotal.setText("￥" + (int) total);
        tvDeliveryFee.setText("￥0");
        tvOrderTotal.setText("￥" + (int) total);
    }
}
