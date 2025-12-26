package com.example.herjourney;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.herjourney.api.ApiClient;
import com.example.herjourney.api.ApiService;
import com.example.herjourney.model.RegisterRequest;
import com.example.herjourney.model.RegisterResponse;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class SignupActivity extends AppCompatActivity {

    EditText edtFullName, edtEmail,edtPassword,edtPasswordConfirm;
    Button btnSignup;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_signup);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        initializeView();
        setupListeners();
    }

    private void setupListeners() {
        btnSignup.setOnClickListener(v->{

            String name =edtFullName.getText().toString();
            String email =edtEmail.getText().toString();
            String password =edtPassword.getText().toString();
            String confirm_password =edtPasswordConfirm.getText().toString();

            registerUser(name, email, password, confirm_password);

        });
    }

    private void registerUser(String name, String email, String password, String confirmPassword) {

        ApiService apiService = ApiClient.getClient().create(ApiService.class);

        RegisterRequest registerRequest =
                new RegisterRequest(name, email, password, confirmPassword);

        Call<RegisterResponse> call =
                apiService.createUser(registerRequest);

        call.enqueue(new Callback<RegisterResponse>() {
            @Override
            public void onResponse(Call<RegisterResponse> call,
                                   Response<RegisterResponse> response) {

                if (response.isSuccessful() && response.body() != null) {

                    RegisterResponse registerResponse = response.body();

                    Intent intent = new Intent(SignupActivity.this, LoginActivity.class);
                    startActivity(intent);
                    finish();

                } else {
                    Toast.makeText(SignupActivity.this,
                            "Registration failed",
                            Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<RegisterResponse> call, Throwable t) {
                Toast.makeText(SignupActivity.this,
                        t.getMessage(),
                        Toast.LENGTH_LONG).show();
            }
        });
    }


    private void initializeView() {
        edtFullName = findViewById(R.id.edtFullName);
        edtEmail = findViewById(R.id.edtEmail);
        edtPassword = findViewById(R.id.edtPassword);
        edtPasswordConfirm = findViewById(R.id.edtPasswordConfirm);
        btnSignup = findViewById(R.id.btnSignup);
    }
}