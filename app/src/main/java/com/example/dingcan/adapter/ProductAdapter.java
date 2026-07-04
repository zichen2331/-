package com.example.dingcan.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.dingcan.CartManager;
import com.example.dingcan.R;
import com.example.dingcan.model.Product;

import java.util.List;

public class ProductAdapter extends RecyclerView.Adapter<ProductAdapter.ProductViewHolder> {

    private Context context;
    private List<Product> products;
    private OnCartChangedListener listener;

    public interface OnCartChangedListener {
        void onCartChanged();
    }

    public ProductAdapter(Context context, List<Product> products, OnCartChangedListener listener) {
        this.context = context;
        this.products = products;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ProductViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_product, parent, false);
        return new ProductViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ProductViewHolder holder, int position) {
        Product product = products.get(position);
        holder.tvName.setText(product.getName());
        holder.tvIngredients.setText(product.getIngredients());
        holder.tvMonthlySales.setText("月售" + product.getMonthlySales());
        holder.tvRating.setText("好评度" + product.getRating());
        holder.tvPrice.setText("￥" + (int) product.getPrice());
        holder.ivImage.setImageResource(product.getImageResId());

        holder.btnAddCart.setOnClickListener(v -> {
            CartManager.getInstance().addToCart(product);
            Toast.makeText(context, "已加入购物车", Toast.LENGTH_SHORT).show();
            if (listener != null) listener.onCartChanged();
        });
    }

    @Override
    public int getItemCount() {
        return products.size();
    }

    static class ProductViewHolder extends RecyclerView.ViewHolder {
        ImageView ivImage;
        TextView tvName, tvIngredients, tvMonthlySales, tvRating, tvPrice;
        Button btnAddCart;

        ProductViewHolder(@NonNull View itemView) {
            super(itemView);
            ivImage = itemView.findViewById(R.id.iv_product_image);
            tvName = itemView.findViewById(R.id.tv_product_name);
            tvIngredients = itemView.findViewById(R.id.tv_ingredients);
            tvMonthlySales = itemView.findViewById(R.id.tv_monthly_sales);
            tvRating = itemView.findViewById(R.id.tv_rating);
            tvPrice = itemView.findViewById(R.id.tv_product_price);
            btnAddCart = itemView.findViewById(R.id.btn_add_cart);
        }
    }
}
