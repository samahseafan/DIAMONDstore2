package com.example.diamondstore;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;

public class LoginFragment extends Fragment {

    private EditText etEmail, etPassword;
    private Button loginBtn, goToSignUp, btnForgotPassword;
    private FirebaseServices fbs;

    public LoginFragment() {}

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_login, container, false);
    }

    @Override
    public void onStart() {
        super.onStart();

        fbs = FirebaseServices.getInstance();

        etEmail = getView().findViewById(R.id.email);
        etPassword = getView().findViewById(R.id.password);
        loginBtn = getView().findViewById(R.id.loginBtn);
        goToSignUp = getView().findViewById(R.id.btnGoToSignUp);
        btnForgotPassword = getView().findViewById(R.id.btnForgotPassword);

        loginBtn.setOnClickListener(v -> loginUser());

        goToSignUp.setOnClickListener(v -> {
            getParentFragmentManager()
                    .beginTransaction()
                    .replace(R.id.frameLayout, new SignupFragment())
                    .addToBackStack(null)
                    .commit();
        });

        btnForgotPassword.setOnClickListener(v -> {
            getParentFragmentManager()
                    .beginTransaction()
                    .replace(R.id.frameLayout, new ForgotPasswordFragment())
                    .addToBackStack(null)
                    .commit();
        });
    }

    private void loginUser() {
        String email = etEmail.getText().toString().trim();
        String password = etPassword.getText().toString().trim();

        if (TextUtils.isEmpty(email)) {
            etEmail.setError("Enter email");
            return;
        }

        if (TextUtils.isEmpty(password)) {
            etPassword.setError("Enter password");
            return;
        }

        fbs.getAuth().signInWithEmailAndPassword(email, password)
                .addOnCompleteListener(task -> {
                    if (task.isSuccessful()) {
                        Toast.makeText(requireContext(), "Login Successful ✅", Toast.LENGTH_SHORT).show();

                        // 🔥 الإضافة: الانتقال مباشرة إلى الصفحة الرئيسية
                        getParentFragmentManager()
                                .beginTransaction()
                                .replace(R.id.frameLayout, new HomeFragment())
                                .commit();

                    } else {
                        String error = task.getException() != null
                                ? task.getException().getMessage()
                                : "Login Failed";

                        Toast.makeText(requireContext(), error, Toast.LENGTH_LONG).show();
                    }
                });
    }
}
