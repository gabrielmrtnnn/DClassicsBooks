package com.example.dclassicsbooks;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class StorePageAdapter extends RecyclerView.Adapter<StorePageAdapter.ViewHolder> {

    List<StoreGroup> list;

    public StorePageAdapter(List<StoreGroup> list) {
        this.list = list;
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {

        FrameLayout card1, card2;
        ImageView img1, img2;
        TextView name1, name2;
        TextView addr1, addr2;
        TextView phone1, phone2;

        public ViewHolder(View itemView) {
            super(itemView);

            card1 = itemView.findViewById(R.id.card1);
            card2 = itemView.findViewById(R.id.card2);

            img1 = card1.findViewById(R.id.imgStore);
            img2 = card2.findViewById(R.id.imgStore);

            name1 = card1.findViewById(R.id.nameStore);
            name2 = card2.findViewById(R.id.nameStore);

            addr1 = card1.findViewById(R.id.addressStore);
            addr2 = card2.findViewById(R.id.addressStore);

            phone1 = card1.findViewById(R.id.phoneStore);
            phone2 = card2.findViewById(R.id.phoneStore);
        }
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_store_page, parent, false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(ViewHolder h, int pos) {
        StoreGroup s = list.get(pos);

        h.img1.setImageResource(s.img1);
        h.img2.setImageResource(s.img2);

        h.name1.setText(s.name1);
        h.name2.setText(s.name2);

        h.addr1.setText(s.addr1);
        h.addr2.setText(s.addr2);

        h.phone1.setText(s.phone1);
        h.phone2.setText(s.phone2);
    }

    @Override
    public int getItemCount() {
        return list.size();
    }
}