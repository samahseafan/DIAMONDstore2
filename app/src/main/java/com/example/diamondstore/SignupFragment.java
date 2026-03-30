package com.example.diamondstore;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import android.provider.MediaStore;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;

public class SignupFragment extends Fragment {

    private EditText etFirstname, etLastname, etEmail, etPassword, etConfirmPassword, etPhone, etAddress;
    private Button btnSignup;
    private ImageView ivUserPhoto, ivBackArrow;
    private FirebaseAuth mAuth;
    private FirebaseFirestore db;

    public SignupFragment() {}

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_signup, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        etFirstname = view.findViewById(R.id.etFirstnameSignupFragment);
        etLastname = view.findViewById(R.id.etLastnameSignupFragment);
        etEmail = view.findViewById(R.id.etUsernameSignup);
        etPassword = view.findViewById(R.id.etPasswordSignup);
        etConfirmPassword = view.findViewById(R.id.etConfirmPasswordSignupFragment);
        etPhone = view.findViewById(R.id.etPhoneSignupFragment);
        etAddress = view.findViewById(R.id.etAddressSignupFragment);

        btnSignup = view.findViewById(R.id.btnSignupSignup);
        ivUserPhoto = view.findViewById(R.id.ivPhotoSignupFragment);
        ivBackArrow = view.findViewById(R.id.ivBack); // السهم أسفل الشاشة

        mAuth = FirebaseAuth.getInstance();
        db = FirebaseFirestore.getInstance();

        // اختيار صورة من المعرض
        ivUserPhoto.setOnClickListener(v -> openGallery());

        // زر التسجيل
        btnSignup.setOnClickListener(v -> {
            String firstname = etFirstname.getText().toString().trim();
            String lastname = etLastname.getText().toString().trim();
            String email = etEmail.getText().toString().trim();
            String password = etPassword.getText().toString().trim();
            String confirmPassword = etConfirmPassword.getText().toString().trim();
            String phone = etPhone.getText().toString().trim();
            String address = etAddress.getText().toString().trim();

            if(firstname.isEmpty() || lastname.isEmpty() || email.isEmpty() ||
                    password.isEmpty() || confirmPassword.isEmpty() || phone.isEmpty() || address.isEmpty()) {
                Toast.makeText(getActivity(), "Please fill all fields", Toast.LENGTH_SHORT).show();
                return;
            }

            if(!password.equals(confirmPassword)) {
                Toast.makeText(getActivity(), "Passwords do not match", Toast.LENGTH_SHORT).show();
                return;
            }

            mAuth.createUserWithEmailAndPassword(email, password)
                    .addOnCompleteListener(task -> {
                        if(task.isSuccessful()) {
                            Toast.makeText(getActivity(), "Signup successful!", Toast.LENGTH_SHORT).show();

                            User user = new User(firstname, lastname, email, phone, address, "");

                            db.collection("users").add(user);

                            // الرجوع مباشرة إلى LoginFragment
                            getParentFragmentManager()
                                    .beginTransaction()
                                    .replace(R.id.frameLayout, new LoginFragment())
                                    .commit();
                        } else {
                            Toast.makeText(getActivity(), "Signup failed: " + task.getException().getMessage(),
                                    Toast.LENGTH_LONG).show();
                        }
                    });
        });

        // السهم أسفل الشاشة للرجوع
        ivBackArrow.setOnClickListener(v -> {
            getParentFragmentManager()
                    .beginTransaction()
                    .replace(R.id.frameLayout, new LoginFragment())
                    .commit();
        });
    }

    private void openGallery() {
        Intent galleryIntent = new Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
        startActivityForResult(galleryIntent, 123);
    }

    @Override
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if(requestCode == 123 && resultCode == getActivity().RESULT_OK && data != null) {
            Uri selectedImageUri = data.getData();
            ivUserPhoto.setImageURI(selectedImageUri);
        }
    }
}