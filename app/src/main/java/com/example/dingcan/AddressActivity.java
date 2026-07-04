package com.example.dingcan;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.dingcan.adapter.AddressAdapter;
import com.example.dingcan.model.Address;

import java.util.List;

public class AddressActivity extends AppCompatActivity {

    private AddressAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_address);

        TextView btnBack = findViewById(R.id.btn_back);
        TextView btnAdd = findViewById(R.id.btn_add);

        btnBack.setOnClickListener(v -> finish());

        btnAdd.setOnClickListener(v -> {
            Intent intent = new Intent(this, EditAddressActivity.class);
            intent.putExtra("mode", "add");
            startActivity(intent);
        });

        RecyclerView recyclerView = findViewById(R.id.recyclerView_addresses);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        List<Address> addresses = UserManager.getInstance().getAddresses();
        adapter = new AddressAdapter(this, addresses, this::refreshAddressList);
        recyclerView.setAdapter(adapter);
    }

    private void refreshAddressList() {
        adapter.updateData(UserManager.getInstance().getAddresses());
    }

    @Override
    protected void onResume() {
        super.onResume();
        refreshAddressList();
    }
}
