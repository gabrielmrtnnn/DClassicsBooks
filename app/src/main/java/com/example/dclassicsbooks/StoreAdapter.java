package com.example.dclassicsbooks;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class StoreAdapter extends RecyclerView.Adapter<StoreAdapter.ViewHolder> {

    private Context context;
    private List<Store> list;

    public StoreAdapter(Context context, List<Store> list) {
        this.context = context;
        this.list = list;
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {

        ImageView imgStore;
        TextView txtStoreName, txtAddress, txtPhone;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            imgStore = itemView.findViewById(R.id.imgStore);
            txtStoreName = itemView.findViewById(R.id.txtStoreName);
            txtAddress = itemView.findViewById(R.id.txtAddress);
            txtPhone = itemView.findViewById(R.id.txtPhone);
        }
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_store_vertical, parent, false);

        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {

        Store store = list.get(position);

        holder.imgStore.setImageResource(store.image);
        holder.txtStoreName.setText(store.name);
        holder.txtAddress.setText(store.address);
        holder.txtPhone.setText(store.phone);
    }

    @Override
    public int getItemCount() {
        return list.size();
    }
}