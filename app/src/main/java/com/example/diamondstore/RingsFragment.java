package com.example.diamondstore;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.diamondstore.FirebaseServices;
import com.example.diamondstore.RingItem;
import com.example.diamondstore.R;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QueryDocumentSnapshot;

import java.util.ArrayList;

public class RingsFragment extends Fragment {

    private RecyclerView recyclerViewRings;
    private RingAdapter adapter;
    private ArrayList<RingItem> ringList;
    private FirebaseFirestore db;

    public RingFragment() {}

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_rings, container, false);
    }

    @Override
    public void onStart() {
        super.onStart();
        init();
        loadRingsFromFirestore();
    }

    private void init() {
        recyclerViewRings = getView().findViewById(R.id.recyclerViewRings);
        recyclerViewRings.setLayoutManager(new GridLayoutManager(getActivity(), 2));
        ringList = new ArrayList<>();
        adapter = new RingAdapter(getActivity(), ringList);
        recyclerViewRings.setAdapter(adapter);

        db = FirebaseServices.getInstance().getFire();
    }

    private void loadRingsFromFirestore() {
        db.collection("rings")
                .get()
                .addOnCompleteListener(task -> {
                    if (task.isSuccessful()) {
                        ringList.clear();
                        for (QueryDocumentSnapshot doc : task.getResult()) {
                            RingItem ring = doc.toObject(RingItem.class);
                            ringList.add(ring);
                        }
                        adapter.notifyDataSetChanged();
                    }
                });
    }
}