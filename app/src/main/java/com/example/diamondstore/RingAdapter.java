package com.example.diamondstore;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentTransaction;
import androidx.recyclerview.widget.RecyclerView;

import com.example.diamondstore.RingItem;
import com.example.diamondstore.R;
import com.squareup.picasso.Picasso;

import java.util.ArrayList;

public class RingAdapter extends RecyclerView.Adapter<RingAdapter.RingViewHolder> {

    private Context context;
    private ArrayList<RingItem> ringList;

    public RingAdapter(Context context, ArrayList<RingItem> ringList) {
        this.context = context;
        this.ringList = ringList;
    }

    @NonNull
    @Override
    public RingViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_ring, parent, false);
        return new RingViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull RingViewHolder holder, int position) {
        RingItem ring = ringList.get(position);

        // تحميل الصورة
        Picasso.get().load(ring.getPhoto()).placeholder(R.drawable.placeholder)
                .into(holder.ivRing);

        holder.tvPrice.setText("$" + ring.getPrice());

        // عند الضغط على الصورة نفتح التفاصيل
        holder.itemView.setOnClickListener(v -> {
            RingDetailsFragment detailsFragment = RingDetailsFragment.newInstance(ring);
            FragmentTransaction ft = ((FragmentActivity) context).getSupportFragmentManager().beginTransaction();
            ft.replace(R.id.frameLayout, detailsFragment);
            ft.addToBackStack(null);
            ft.commit();
        });
    }

    @Override
    public int getItemCount() {
        return ringList.size();
    }

    public static class RingViewHolder extends RecyclerView.ViewHolder {

        ImageView ivRing;
        TextView tvPrice;

        public RingViewHolder(@NonNull View itemView) {
            super(itemView);
            ivRing = itemView.findViewById(R.id.ivRingItem);
            tvPrice = itemView.findViewById(R.id.tvRingPrice);
        }
    }
}