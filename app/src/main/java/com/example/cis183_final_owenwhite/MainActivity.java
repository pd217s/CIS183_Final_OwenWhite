package com.example.cis183_final_owenwhite;

import static android.view.View.GONE;
import static android.view.View.VISIBLE;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private Button btn_newUser;
    private Button btn_highScores;
    private Button btn_signIn;

    private EditText et_username;
    private EditText et_password;

    private TextView tv_errorDisplay;
    private DatabaseHelper databaseHelper ;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        setVariablesInScene();
        setOnClick();
        databaseHelper.logAllUsers();
        databaseHelper.logAllScores();
    }

    private void setVariablesInScene()
    {
        btn_newUser = findViewById(R.id.btn_main_v_newUser);
        btn_highScores = findViewById(R.id.btn_main_v_highScores);
        btn_signIn = findViewById(R.id.btn_main_v_signIn);

        et_password = findViewById(R.id.et_main_v_password);
        et_username = findViewById(R.id.et_main_v_email);

        tv_errorDisplay = findViewById(R.id.tv_main_v_errorDisplay);

        tv_errorDisplay.setVisibility(GONE);
        databaseHelper = new DatabaseHelper(this);
    }
    private void setOnClick()
    {
        btn_newUser.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(MainActivity.this, AddUserActivity.class));
            }
        });
        btn_highScores.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(MainActivity.this, HighScoresActivity.class));
            }
        });
        btn_signIn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                if (databaseHelper.verifyUserSignIn(et_username.getText().toString(), et_password.getText().toString()))
                {
                    tv_errorDisplay.setVisibility(GONE);
                    SessionData.setSelectedUser(databaseHelper.getUser(et_username.getText().toString()));
                    startActivity(new Intent(MainActivity.this, GameViewActivity.class));
                }
                else
                    displayError("INVALID INPUT");

            }
        });
    }

    private void displayError(String displayText)
    {
        tv_errorDisplay.setVisibility(VISIBLE);
        tv_errorDisplay.setText(displayText);
    }



}