package com.example.dingcan;

import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.dingcan.model.Address;

public class EditAddressActivity extends AppCompatActivity {

    private String mode;
    private int editIndex = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_address);

        mode = getIntent().getStringExtra("mode");
        if ("edit".equals(mode)) {
            editIndex = getIntent().getIntExtra("index", -1);
        }

        TextView btnBack = findViewById(R.id.btn_back);
        EditText etName = findViewById(R.id.et_name);
        EditText etPhone = findViewById(R.id.et_phone);
        EditText etDetail = findViewById(R.id.et_detail);
        CheckBox cbDefault = findViewById(R.id.cb_default);
        Button btnSave = findViewById(R.id.btn_save);

        btnBack.setOnClickListener(v -> finish());

        if ("edit".equals(mode) && editIndex >= 0) {
            Address address = UserManager.getInstance().getAddresses().get(editIndex);
            etName.setText(address.getName());
            etPhone.setText(address.getPhone());
            etDetail.setText(address.getDetail());
            cbDefault.setChecked(address.isDefault());
        }

        btnSave.setOnClickListener(v -> {
            String name = etName.getText().toString().trim();
            String phone = etPhone.getText().toString().trim();
            String detail = etDetail.getText().toString().trim();
            boolean isDefault = cbDefault.isChecked();

            if (name.isEmpty() || phone.isEmpty() || detail.isEmpty()) {
                Toast.makeText(this, "请填写完整信息", Toast.LENGTH_SHORT).show();
                return;
            }

            Address address = new Address(name, phone, detail, isDefault);

            if ("edit".equals(mode) && editIndex >= 0) {
                UserManager.getInstance().updateAddress(editIndex, address);
                Toast.makeText(this, "地址修改成功", Toast.LENGTH_SHORT).show();
            } else {
                UserManager.getInstance().addAddress(address);
                Toast.makeText(this, "地址添加成功", Toast.LENGTH_SHORT).show();
            }

            finish();
        });
    }
}
