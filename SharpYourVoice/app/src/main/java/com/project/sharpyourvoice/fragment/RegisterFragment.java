package com.project.sharpyourvoice.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.ViewModelProvider; // Import this

import com.project.sharpyourvoice.R;
import com.project.sharpyourvoice.dto.user.RegisterDto; // Import this
import com.project.sharpyourvoice.viewmodel.UserViewModel; // Import this

public class RegisterFragment extends Fragment {

    private EditText usernameInput, emailInput, phoneInput, passwordInput, confirmPasswordInput;
    private Button signUpButton;
    private TextView signInLink;
    private ProgressBar progressBar;
    private UserViewModel userViewModel;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_register, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        userViewModel = new ViewModelProvider(this).get(UserViewModel.class);
        usernameInput = view.findViewById(R.id.username_input);
        emailInput = view.findViewById(R.id.email_input);
        phoneInput = view.findViewById(R.id.phone_input);
        passwordInput = view.findViewById(R.id.password_input);
        confirmPasswordInput = view.findViewById(R.id.confirm_password_input);
        signUpButton = view.findViewById(R.id.sign_up_button);
        signInLink = view.findViewById(R.id.sign_in_link);
        progressBar = view.findViewById(R.id.progressBar);

        signUpButton.setOnClickListener(v -> handleRegister());

        signInLink.setOnClickListener(v -> {
            if (getActivity() != null) {
                getActivity().getSupportFragmentManager().popBackStack();
            }
        });

        setupObservers();
    }

    private void handleRegister() {
        String username = usernameInput.getText().toString().trim();
        String email = emailInput.getText().toString().trim();
        String phone = phoneInput.getText().toString().trim();
        String password = passwordInput.getText().toString().trim();
        String confirmPassword = confirmPasswordInput.getText().toString().trim();

        if (username.isEmpty() || email.isEmpty() || password.isEmpty()) {
            Toast.makeText(getContext(), "Please fill username, email, and password", Toast.LENGTH_SHORT).show();
            return;
        }

        if (!password.equals(confirmPassword)) {
            Toast.makeText(getContext(), "Passwords do not match", Toast.LENGTH_SHORT).show();
            return;
        }

        progressBar.setVisibility(View.VISIBLE);
        signUpButton.setEnabled(false);

        RegisterDto registerDto = new RegisterDto(username, email, phone, password);
        userViewModel.register(registerDto);
    }
    private void setupObservers() {
        userViewModel.getRegisterResult().observe(getViewLifecycleOwner(), response -> {
            progressBar.setVisibility(View.GONE);
            signUpButton.setEnabled(true);

            if (response != null && response.isSuccess()) {
                Toast.makeText(getContext(), "Registration Successful! Please log in.", Toast.LENGTH_LONG).show();
                if (getActivity() != null) {
                    getActivity().getSupportFragmentManager().popBackStack();
                }
            } else {
                String errorMessage = "Registration failed. Please try again.";
                if (response != null && response.getError() != null && response.getError().getMessage() != null) {
                    errorMessage = response.getError().getMessage();
                }
                Toast.makeText(getContext(), errorMessage, Toast.LENGTH_SHORT).show();
            }
        });
    }

}
