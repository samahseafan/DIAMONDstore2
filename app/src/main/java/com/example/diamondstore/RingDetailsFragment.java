package com.example.diamondstore;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.diamondstore.R;
import com.example.diamondstore.RingItem;
import com.squareup.picasso.Picasso;

public class RingDetailsFragment extends Fragment {

    private static final String ARG_RING = "arg_ring";

    private RingItem ring;

    public static RingDetailsFragment newInstance(RingItem ring) {
        RingDetailsFragment fragment = new RingDetailsFragment();
        Bundle args = new Bundle();
        args.putSerializable(ARG_RING, ring);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            ring = (RingItem) getArguments().getSerializable(ARG_RING);
        }
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_ring_details, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        ImageView ivRing = view.findViewById(R.id.ivRingDetail);
        TextView tvType = view.findViewById(R.id.tvRingType);
        TextView tvSize = view.findViewById(R.id.tvRingSize);
        TextView tvWeight = view.findViewById(R.id.tvRingWeight);
        TextView tvColor = view.findViewById(R.id.tvRingColor);
        TextView tvManufacturer = view.findViewById(R.id.tvRingManufacturer);
        TextView tvCountry = view.findViewById(R.id.tvRingCountry);
        TextView tvPrice = view.findViewById(R.id.tvRingPrice);

        if (ring != null) {
            Picasso.get().load(ring.getImageUrl()).placeholder(R.drawable.placeholder).into(ivRing);
            tvType.setText("Type: " + ring.getType());
            tvSize.setText("Size: " + ring.getSize());
            tvWeight.setText("Weight: " + ring.getWeight());
            tvColor.setText("Color: " + ring.getDiamondColor());
            tvManufacturer.setText("Manufacturer: " + ring.getManufacturer());
            tvCountry.setText("Country: " + ring.getCountry());
            tvPrice.setText("Price: $" + ring.getPrice());
        }
    }
}