package com.example.cis183_final_owenwhite;

import android.content.Intent;
import android.os.Bundle;

import static android.view.View.GONE;
import static android.view.View.VISIBLE;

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

public class AddUserActivity extends AppCompatActivity {

    private Button btn_back;
    private Button btn_save;

    private TextView tv_errorDisplay;

    private EditText et_email;
    private EditText et_firstName;
    private EditText et_lastName;
    private EditText et_password;

    private DatabaseHelper databaseHelper;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_adduser);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        setVariables();
        setOnClick();
    }

    private void setVariables ()
    {
        btn_back = findViewById(R.id.btn_addUser_v_back);
        btn_save = findViewById(R.id.btn_addUser_v_save);

        et_email = findViewById(R.id.et_addUser_v_email);
        et_firstName =findViewById(R.id.et_addUser_v_firstName);
        et_lastName = findViewById(R.id.et_addUser_v_lastName);
        et_password = findViewById(R.id.et_addUser_v_password);

        databaseHelper = new DatabaseHelper(this);

        tv_errorDisplay = findViewById(R.id.tv_addUser_v_errorDisplay);
        tv_errorDisplay.setVisibility(GONE);
    }

    private void setOnClick()
    {
        btn_back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(AddUserActivity.this, MainActivity.class));
            }
        });
        btn_save.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String emailToSave = et_email.getText().toString();
                String firstNameToSave = et_firstName.getText().toString();
                String lastNameToSave = et_lastName.getText().toString();
                String passwordToSave = et_password.getText().toString();
                User userToSave = new User(emailToSave, firstNameToSave, lastNameToSave, passwordToSave);

                if (databaseHelper.addUser(userToSave))
                {
                    et_email.setText("");
                    et_firstName.setText("");
                    et_lastName.setText("");
                    et_password.setText("");
                    tv_errorDisplay.setVisibility(GONE);
                }
                else
                    displayError("Email Taken");
            }
        });
    }

    private void displayError(String displayText)
    {
        tv_errorDisplay.setVisibility(VISIBLE);
        tv_errorDisplay.setText(displayText);
    }
}
