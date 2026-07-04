package com.example.dingcan.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.dingcan.R;
import com.example.dingcan.model.CartItem;
import com.example.dingcan.model.Order;

import java.util.List;

public class OrderAdapter extends RecyclerView.Adapter<OrderAdapter.OrderViewHolder> {

    private Context context;
    private List<Order> orders;

    public OrderAdapter(Context context, List<Order> orders) {
        this.context = context;
        this.orders = orders;
    }

    @NonNull
    @Override
    public OrderViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_order, parent, false);
        return new OrderViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull OrderViewHolder holder, int position) {
        Order order = orders.get(position);
        holder.tvOrderId.setText("订单号：" + order.getId());
        holder.tvOrderStatus.setText(order.getStatus());
        holder.tvOrderTime.setText(order.getTime());
        holder.tvOrderTotal.setText("￥" + (int) order.getTotalPrice());

        holder.layoutItems.removeAllViews();
        for (CartItem item : order.getItems()) {
            TextView tvItem = new TextView(context);
            tvItem.setText(item.getProduct().getName() + " x" + item.getQuantity());
            tvItem.setTextSize(14);
            tvItem.setTextColor(0xFF666666);
            holder.layoutItems.addView(tvItem);
        }
    }

    @Override
    public int getItemCount() {
        return orders.size();
    }

    static class OrderViewHolder extends RecyclerView.ViewHolder {
        TextView tvOrderId, tvOrderStatus, tvOrderTime, tvOrderTotal;
        LinearLayout layoutItems;

        OrderViewHolder(@NonNull View itemView) {
            super(itemView);
            tvOrderId = itemView.findViewById(R.id.tv_order_id);
            tvOrderStatus = itemView.findViewById(R.id.tv_order_status);
            tvOrderTime = itemView.findViewById(R.id.tv_order_time);
            tvOrderTotal = itemView.findViewById(R.id.tv_order_total);
            layoutItems = itemView.findViewById(R.id.layout_order_items);
        }
    }
}
