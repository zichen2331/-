package com.example.dingcan;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.dingcan.adapter.OrderAdapter;
import com.example.dingcan.model.Order;

import java.util.List;

public class OrdersActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_orders);

        TextView btnBack = findViewById(R.id.btn_back);
        btnBack.setOnClickListener(v -> finish());

        RecyclerView recyclerView = findViewById(R.id.recyclerView_orders);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        List<Order> orders = UserManager.getInstance().getOrders();
        if (orders.isEmpty()) {
            recyclerView.setVisibility(View.GONE);
            TextView tvEmpty = findViewById(R.id.tv_empty);
            if (tvEmpty != null) tvEmpty.setVisibility(View.VISIBLE);
        } else {
            OrderAdapter adapter = new OrderAdapter(this, orders);
            recyclerView.setAdapter(adapter);
        }
    }
}
