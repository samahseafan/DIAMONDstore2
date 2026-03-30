package com.example.diamondstore;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;

import android.provider.MediaStore;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

import com.example.diamondstore.FirebaseServices;
import com.example.diamondstore.RingItem;
import com.example.diamondstore.MainActivity;
import com.example.diamondstore.R;
import com.example.diamondstore.Utils;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.firestore.DocumentReference;

import java.util.UUID;

public class AddRingFragment extends Fragment {

    private static final int GALLERY_REQUEST_CODE = 123;
    private ImageView imgRing;
    private EditText etType, etShape, etSize, etWeight, etColor, etManufacturer, etCountry, etPrice;
    private Button btnAddRing;
    private FirebaseServices fbs;
    private Utils utils;

    public AddRingFragment() {}

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_add_ring, container, false);
    }

    @Override
    public void onStart() {
        super.onStart();
        init();
    }

    private void init() {
        fbs = FirebaseServices.getInstance();
        utils = Utils.getInstance();

        imgRing = getView().findViewById(R.id.ivRingAddFragment);
        etType = getView().findViewById(R.id.etTypeRing);
        etShape = getView().findViewById(R.id.etShapeRing);
        etSize = getView().findViewById(R.id.etSizeRing);
        etWeight = getView().findViewById(R.id.etWeightRing);
        etColor = getView().findViewById(R.id.etColorRing);
        etManufacturer = getView().findViewById(R.id.etManufacturerRing);
        etCountry = getView().findViewById(R.id.etCountryRing);
        etPrice = getView().findViewById(R.id.etPriceRing);
        btnAddRing = getView().findViewById(R.id.btnAddRing);

        imgRing.setOnClickListener(v -> openGallery());

        btnAddRing.setOnClickListener(v -> addRingToFirestore());
    }

    private void openGallery() {
        Intent galleryIntent = new Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
        startActivityForResult(galleryIntent, GALLERY_REQUEST_CODE);
    }

    @Override
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == GALLERY_REQUEST_CODE && resultCode == getActivity().RESULT_OK && data != null) {
            Uri selectedImageUri = data.getData();
            imgRing.setImageURI(selectedImageUri);
            utils.uploadImage(getActivity(), selectedImageUri);
        }
    }

    private void addRingToFirestore() {
        String type = etType.getText().toString().trim();
        String shape = etShape.getText().toString().trim();
        String size = etSize.getText().toString().trim();
        String weight = etWeight.getText().toString().trim();
        String color = etColor.getText().toString().trim();
        String manufacturer = etManufacturer.getText().toString().trim();
        String country = etCountry.getText().toString().trim();
        String price = etPrice.getText().toString().trim();

        if (type.isEmpty() || shape.isEmpty() || size.isEmpty() || weight.isEmpty() || color.isEmpty()
                || manufacturer.isEmpty() || country.isEmpty() || price.isEmpty()) {
            Toast.makeText(getActivity(), "Please fill all fields!", Toast.LENGTH_SHORT).show();
            return;
        }

        RingItem ring;
        String imageUrl = fbs.getSelectedImageURL() != null ? fbs.getSelectedImageURL().toString() : "";

        ring = new RingItem(UUID.randomUUID().toString(), type, shape, size, weight, color, manufacturer, country, price, imageUrl);

        fbs.getFire().collection("rings").add(ring)
                .addOnSuccessListener(documentReference -> {
                    Toast.makeText(getActivity(), "Ring added successfully!", Toast.LENGTH_SHORT).show();
                    goToRingsList();
                })
                .addOnFailureListener(e -> Toast.makeText(getActivity(), "Failed: " + e.getMessage(), Toast.LENGTH_SHORT).show());
    }

    private void goToRingsList() {
        FragmentTransaction ft = getActivity().getSupportFragmentManager().beginTransaction();
        ft.replace(R.id.frameLayout, new RingsFragment());
        ft.commit();
    }
}