package com.example.diamondstore;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class HomeFragment extends Fragment {

    private Button btnRings, btnBracelets, btnEarrings, btnNecklaces;

    public HomeFragment() {
        // Required empty public constructor
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        // ربط XML بالFragment
        View view = inflater.inflate(R.layout.fragment_home, container, false);

        // تعريف الأزرار
        btnRings = view.findViewById(R.id.btnRings);
        btnBracelets = view.findViewById(R.id.btnBracelets);
        btnEarrings = view.findViewById(R.id.btnEarrings);
        btnNecklaces = view.findViewById(R.id.btnNecklaces);

        // ربط الأزرار مع فتح الفراجمينت المناسب
        btnRings.setOnClickListener(v -> openFragment(new RingsFragment()));
        btnBracelets.setOnClickListener(v -> openFragment(new BraceletsFragment()));
        btnEarrings.setOnClickListener(v -> openFragment(new EarringsFragment()));
        btnNecklaces.setOnClickListener(v -> openFragment(new NecklacesFragment()));

        return view;
    }

    // دالة لفتح أي Fragment
    private void openFragment(Fragment fragment) {
        if (getActivity() instanceof MainActivity) {
            ((MainActivity) getActivity()).pushFragment(fragment);
        }
    }
}