package com.example.dingcan.adapter;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.dingcan.R;
import com.example.dingcan.ShopDetailActivity;
import com.example.dingcan.model.Shop;

import java.util.List;

public class ShopAdapter extends RecyclerView.Adapter<ShopAdapter.ShopViewHolder> {

    private Context context;
    private List<Shop> shops;

    public ShopAdapter(Context context, List<Shop> shops) {
        this.context = context;
        this.shops = shops;
    }

    @NonNull
    @Override
    public ShopViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_shop, parent, false);
        return new ShopViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ShopViewHolder holder, int position) {
        Shop shop = shops.get(position);
        holder.tvName.setText(shop.getName());
        holder.tvMonthlySales.setText("月售" + shop.getMonthlySales());
        holder.tvDeliveryTime.setText(shop.getDeliveryTime());
        holder.tvPriceInfo.setText("起送￥" + (int) shop.getMinOrderPrice() + " | 配送￥" + (int) shop.getDeliveryFee());
        holder.tvPromotion.setText(shop.getPromotion());
        holder.ivImage.setImageResource(shop.getImageResId());

        holder.itemView.setOnClickListener(v -> {
            Intent intent = new Intent(context, ShopDetailActivity.class);
            intent.putExtra("shop", shop);
            context.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return shops.size();
    }

    static class ShopViewHolder extends RecyclerView.ViewHolder {
        ImageView ivImage;
        TextView tvName, tvMonthlySales, tvDeliveryTime, tvPriceInfo, tvPromotion;

        ShopViewHolder(@NonNull View itemView) {
            super(itemView);
            ivImage = itemView.findViewById(R.id.iv_shop_image);
            tvName = itemView.findViewById(R.id.tv_shop_name);
            tvMonthlySales = itemView.findViewById(R.id.tv_monthly_sales);
            tvDeliveryTime = itemView.findViewById(R.id.tv_delivery_time);
            tvPriceInfo = itemView.findViewById(R.id.tv_price_info);
            tvPromotion = itemView.findViewById(R.id.tv_promotion);
        }
    }
}
