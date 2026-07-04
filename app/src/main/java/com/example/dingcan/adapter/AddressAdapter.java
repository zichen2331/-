package com.example.dingcan.adapter;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.dingcan.EditAddressActivity;
import com.example.dingcan.R;
import com.example.dingcan.UserManager;
import com.example.dingcan.model.Address;

import java.util.List;

public class AddressAdapter extends RecyclerView.Adapter<AddressAdapter.AddressViewHolder> {

    private Context context;
    private List<Address> addresses;
    private OnAddressChangedListener listener;

    public interface OnAddressChangedListener {
        void onAddressChanged();
    }

    public AddressAdapter(Context context, List<Address> addresses, OnAddressChangedListener listener) {
        this.context = context;
        this.addresses = addresses;
        this.listener = listener;
    }

    @NonNull
    @Override
    public AddressViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_address, parent, false);
        return new AddressViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull AddressViewHolder holder, int position) {
        Address address = addresses.get(position);
        holder.tvName.setText(address.getName());
        holder.tvPhone.setText(address.getPhone());
        holder.tvDetail.setText(address.getDetail());

        if (address.isDefault()) {
            holder.tvDefaultTag.setVisibility(View.VISIBLE);
        } else {
            holder.tvDefaultTag.setVisibility(View.GONE);
        }

        holder.btnEdit.setOnClickListener(v -> {
            Intent intent = new Intent(context, EditAddressActivity.class);
            intent.putExtra("mode", "edit");
            intent.putExtra("index", position);
            context.startActivity(intent);
        });

        holder.btnDelete.setOnClickListener(v -> {
            UserManager.getInstance().removeAddress(position);
            if (listener != null) listener.onAddressChanged();
        });
    }

    @Override
    public int getItemCount() {
        return addresses.size();
    }

    public void updateData(List<Address> newAddresses) {
        this.addresses = newAddresses;
        notifyDataSetChanged();
    }

    static class AddressViewHolder extends RecyclerView.ViewHolder {
        TextView tvName, tvPhone, tvDetail, tvDefaultTag, btnEdit, btnDelete;

        AddressViewHolder(@NonNull View itemView) {
            super(itemView);
            tvName = itemView.findViewById(R.id.tv_address_name);
            tvPhone = itemView.findViewById(R.id.tv_address_phone);
            tvDetail = itemView.findViewById(R.id.tv_address_detail);
            tvDefaultTag = itemView.findViewById(R.id.tv_default_tag);
            btnEdit = itemView.findViewById(R.id.btn_edit);
            btnDelete = itemView.findViewById(R.id.btn_delete);
        }
    }
}
