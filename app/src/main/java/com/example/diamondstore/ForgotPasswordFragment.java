package com.example.diamondstore;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;

import com.google.firebase.auth.FirebaseAuth;

public class ForgotPasswordFragment extends Fragment {

    private EditText etEmail;
    private Button btnResetPassword;
    private ImageView ivBackArrow;
    private FirebaseAuth mAuth;

    public ForgotPasswordFragment() {
        // Required empty constructor
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_forgot_password, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        etEmail = view.findViewById(R.id.etForgotPassword);
        btnResetPassword = view.findViewById(R.id.btnResetPassword);
        ivBackArrow = view.findViewById(R.id.ivBack);

        mAuth = FirebaseAuth.getInstance();

        // 🔐 زر إعادة تعيين كلمة المرور
        btnResetPassword.setOnClickListener(v -> {
            String email = etEmail.getText().toString().trim();

            if (TextUtils.isEmpty(email)) {
                etEmail.setError("Enter your email");
                return;
            }

            mAuth.sendPasswordResetEmail(email)
                    .addOnCompleteListener(task -> {
                        if(task.isSuccessful()) {
                            Toast.makeText(getActivity(), "Reset email sent! Check your inbox ✅", Toast.LENGTH_LONG).show();

                            // الرجوع مباشرة إلى صفحة Login
                            getParentFragmentManager()
                                    .beginTransaction()
                                    .replace(R.id.frameLayout, new LoginFragment())
                                    .commit();

                        } else {
                            String error = task.getException() != null ? task.getException().getMessage() : "Failed to send reset email";
                            Toast.makeText(getActivity(), error, Toast.LENGTH_LONG).show();
                        }
                    });
        });

        // 🔙 السهم أسفل الشاشة للرجوع
        ivBackArrow.setOnClickListener(v -> {
            getParentFragmentManager()
                    .beginTransaction()
                    .replace(R.id.frameLayout, new LoginFragment())
                    .commit();
        });
    }
}