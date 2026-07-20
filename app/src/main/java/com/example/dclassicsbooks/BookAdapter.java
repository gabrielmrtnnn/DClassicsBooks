package com.example.dclassicsbooks;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class BookAdapter extends RecyclerView.Adapter<BookAdapter.ViewHolder> {

    List<Book> list;
    Context context;

    public BookAdapter(Context context, List<Book> list) {
        this.context = context;
        this.list = list;
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView img;
        TextView title, author, price;

        public ViewHolder(View itemView) {
            super(itemView);
            img = itemView.findViewById(R.id.imgBook);
            title = itemView.findViewById(R.id.txtTitle);
            author = itemView.findViewById(R.id.txtAuthor);
            price = itemView.findViewById(R.id.txtPrice);
        }
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_book, parent, false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Book b = list.get(position);
        holder.img.setImageResource(b.image);
        holder.title.setText(b.title);
        holder.author.setText(b.author);
        holder.price.setText(b.price);

        holder.itemView.setOnClickListener(v -> {
            Intent intent = new Intent(context, BookDetailActivity.class);
            intent.putExtra("image", b.getImage());
            intent.putExtra("detailImage", b.getDetailImage());
            intent.putExtra("title", b.getTitle());
            intent.putExtra("author", b.getAuthor());
            intent.putExtra("price", b.getPrice());
            intent.putExtra("genre", b.getGenre());
            intent.putExtra("description", b.description);
            intent.putExtra("authorDescription", b.authorDescription);
            context.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return list.size();
    }
}