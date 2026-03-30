package com.example.diamondstore;

import android.content.Context;
import android.net.Uri;
import android.widget.Toast;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.storage.FirebaseStorage;
import com.google.firebase.storage.StorageReference;

public class FirebaseServices {

    private static FirebaseServices instance;

    private FirebaseAuth auth;
    private FirebaseFirestore fire;
    private FirebaseStorage storage;

    private Uri selectedImageURL; // لتخزين رابط الصورة المؤقتة

    private FirebaseServices() {
        auth = FirebaseAuth.getInstance();
        fire = FirebaseFirestore.getInstance();
        storage = FirebaseStorage.getInstance();
    }

    // Singleton: الطريقة التي نستخدمها في أي كلاس
    public static FirebaseServices getInstance() {
        if (instance == null) {
            instance = new FirebaseServices();
        }
        return instance;
    }

    // Getters
    public FirebaseAuth getAuth() {
        return auth;
    }

    public FirebaseFirestore getFire() {
        return fire;
    }

    public FirebaseStorage getStorage() {
        return storage;
    }

    public Uri getSelectedImageURL() {
        return selectedImageURL;
    }

    public void setSelectedImageURL(Uri uri) {
        this.selectedImageURL = uri;
    }

    // رفع الصورة إلى Firebase Storage (اختياري)
    public void uploadImage(Context context, Uri imageUri) {
        if (imageUri == null) return;

        StorageReference storageRef = storage.getReference().child("users_images/" + imageUri.getLastPathSegment());
        storageRef.putFile(imageUri)
                .addOnSuccessListener(taskSnapshot -> {
                    storageRef.getDownloadUrl().addOnSuccessListener(uri -> {
                        selectedImageURL = uri; // حفظ رابط الصورة
                    });
                })
                .addOnFailureListener(e -> {
                    Toast.makeText(context, "Failed to upload image", Toast.LENGTH_SHORT).show();
                });
    }
}
