package com.project.sharpyourvoice.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import com.project.sharpyourvoice.R;
import com.project.sharpyourvoice.dto.response.AccessTokenResponse;
import com.project.sharpyourvoice.dto.user.LoginDto;
import com.project.sharpyourvoice.viewmodel.UserViewModel;

public class LoginFragment extends Fragment {

    private UserViewModel userViewModel;

    private EditText emailInput;
    private EditText passwordInput;
    private Button signInButton;
    private ProgressBar progressBar;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_login, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);


        userViewModel = new ViewModelProvider(this).get(UserViewModel.class);

        emailInput = view.findViewById(R.id.email_phone_input);
        passwordInput = view.findViewById(R.id.password_input);
        signInButton = view.findViewById(R.id.sign_in_button);


        if (getActivity() != null) {
            progressBar = getActivity().findViewById(R.id.progressBar);
        }

        signInButton.setOnClickListener(v -> {
            handleSignIn();
        });
        setupObservers();
    }

    private void handleSignIn() {
        String email = emailInput.getText().toString().trim();
        String password = passwordInput.getText().toString().trim();
        if (email.isEmpty() || password.isEmpty()) {
            Toast.makeText(getContext(), "Email and password cannot be empty", Toast.LENGTH_SHORT).show();
            return;
        }

        if(progressBar != null) progressBar.setVisibility(View.VISIBLE);
        signInButton.setEnabled(false);
        LoginDto loginDto = new LoginDto(email, password);

        userViewModel.login(loginDto);
    }

// In LoginFragment.java

    private void setupObservers() {
        userViewModel.getLoginResult().observe(getViewLifecycleOwner(), response -> {
            if(progressBar != null) progressBar.setVisibility(View.GONE);
            signInButton.setEnabled(true);
            if (response != null) {
                String token = response.getAccessToken();
                if (token != null && !token.isEmpty()) {
                    Toast.makeText(getContext(), "Login Successful!", Toast.LENGTH_LONG).show();
                    System.out.println("Access Token: " + token);

                    // TODO: Save the token and navigate.

                } else {
                    Toast.makeText(getContext(), "Login Failed: Server returned an empty token.", Toast.LENGTH_SHORT).show();
                }

            } else {
                Toast.makeText(getContext(), "Login Failed. Please check credentials.", Toast.LENGTH_LONG).show();
            }
        });
    }
}
