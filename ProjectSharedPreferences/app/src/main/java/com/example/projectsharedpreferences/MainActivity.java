package com.example.projectsharedpreferences;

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

public class MainActivity extends AppCompatActivity {

    private EditText editTextUserName, editTextPassword;
    private Button buttonLogin;

    private  static  final String [][] USERS ={
            { "budi", "123", "Budi A" },
            { "adi", "abc", "Adi B" }
    };

    private  SharedPrefManager sharedPrefManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        sharedPrefManager = SharedPrefManager.getInstance(this);

        if(sharedPrefManager.isLoggedIn()){
            goToHome();
            return;
        }


        editTextUserName = findViewById(R.id.edit_text_username);
        editTextPassword = findViewById(R.id.edit_text_password);
        buttonLogin = findViewById(R.id.button_login);

        buttonLogin.setOnClickListener(v -> processLogin());

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    private void processLogin(){
        String inputUser = editTextUserName.getText().toString().trim();
        String inputPassword = editTextPassword.getText().toString().trim();

        if (inputUser.isEmpty() || inputPassword.isEmpty()){
            Toast
                    .makeText(this, "Invalid Username and Password", Toast.LENGTH_SHORT)
                    .show();
            return;
        }
        String nameOfUser = null;
        for (String[] user : USERS){
            if(user[0].equals(inputUser) && user[1].equals(inputPassword)){
                nameOfUser = user[2];
                break;
            }
        }
        if(nameOfUser != null){
            sharedPrefManager.saveLoginSession(inputUser, nameOfUser);
            goToHome();
        }else {
            Toast
                    .makeText(this, "Username and Password Incorrect", Toast.LENGTH_SHORT)
                    .show();
        }
    }

    private  void goToHome(){
        Intent intent = new Intent(this, HomeActivity.class);
        startActivity(intent);
        finish();
    }
}