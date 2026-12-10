package com.example.cis183_final_owenwhite;

import static java.lang.Integer.parseInt;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.Objects;

public class HighScoresActivity extends AppCompatActivity {
    //objects
    private Spinner sp_userSelect;
    private Spinner sp_filterSelect;
    private ListView lv;
    private EditText et_low;
    private EditText et_high;
    private Button btn_back;
    private Button btn_search;

    //java
    private ArrayList<User> userArrayList;
    private ArrayList<Score> scoreArrayList;

    private ArrayList<User> sortedUserArrayList;
    private ArrayList<Score> sortedScoreArrayList;

    private DatabaseHelper databaseHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_highscores);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        setVariables();
        sortByUsernName();
        setOnClick();
    }
    private void setVariables()
    {
        sp_userSelect = findViewById(R.id.sp_highscors_v_players);
        sp_filterSelect = findViewById(R.id.sp_highScores_v_options);
        btn_back =findViewById(R.id.btn_highscores_v_back);
        btn_search = findViewById(R.id.btn_highscores_v_search);
        et_low = findViewById(R.id.et_highscores_v_low);
        et_high =findViewById(R.id.et_highscores_v_high);
        databaseHelper = new DatabaseHelper(this);
        lv = findViewById(R.id.lv_highscores_v_list);

        scoreArrayList = databaseHelper.getScoreArrayList();
        userArrayList = databaseHelper.getUsersArrayList();

        setFilterSearchOptions();
        setUserSearOptions();

    }

    private void setOnClick()
    {
        btn_search.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                search();
            }
        });

        btn_back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(HighScoresActivity.this, MainActivity.class));
            }
        });
    }

    private void setFilterSearchOptions()
    {
        ArrayList<String> options = new ArrayList<>();
        options.add("email");
        options.add("score");
        options.add("min max");
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, options);
        sp_filterSelect.setAdapter(adapter);
    }
    private void setUserSearOptions()
    {
        ArrayList<String> options = new ArrayList<>();
        for (User user : userArrayList)
            options.add(user.getEmail());

        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, options);
        sp_userSelect.setAdapter(adapter);
    }
    private void search()
    {
        int selectedSearch = sp_filterSelect.getSelectedItemPosition();

        if (selectedSearch == 0) sortByUsernName();
        else if (selectedSearch == 1) sortByScore();
        else if (selectedSearch == 2) sortByMinMax();
    }
    private void sortByUsernName()
    {
//        Log.d("step", "1");
        ArrayList<Integer> intSorted = new ArrayList<>();
        ArrayList<String> stringDisplay = new ArrayList<>();
//        Log.d("step", "2");
        User selectedUser = userArrayList.get(sp_userSelect.getSelectedItemPosition());
//        Log.d("step", "3");
        for (int i = 0; i < scoreArrayList.size(); i++)
        {
//            Log.d("step", "4");
            if (Objects.equals(scoreArrayList.get(i).getEmail(), selectedUser.getEmail()))
                intSorted.add(scoreArrayList.get(i).getRemainingScore());
//            Log.d("step", "5");

        }
//        Log.d("step", "6");
        intSorted.sort(Integer::compareTo);
//        Log.d("step", "7");

        for (int i = 0; i < intSorted.size(); i++)
        {
            stringDisplay.add(selectedUser.getEmail() + ":  " + intSorted.get(i));
        }


        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, stringDisplay);
//        Log.d("step", "8");
        lv.setAdapter(adapter);
//        Log.d("step", "9");
    }

    private void sortByScore()
    {
        ArrayList<Integer> integerArrayList = new ArrayList<>();
        ArrayList<String> stringDisplay = new ArrayList<>();

        for (int i = 0; i < scoreArrayList.size(); i++)
            integerArrayList.add(scoreArrayList.get(i).getRemainingScore());

        integerArrayList.sort(Integer::compareTo);
        for (int i = 0; i < integerArrayList.size(); i++)
        {
            for (int j = 0; j < scoreArrayList.size(); j++)
            {
                if (integerArrayList.get(i) == scoreArrayList.get(j).getRemainingScore())
                    stringDisplay.add(scoreArrayList.get(j).getEmail() + ":  " + integerArrayList.get(i));
            }

        }
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, stringDisplay);
//        Log.d("step", "8");
        lv.setAdapter(adapter);
    }

    private void sortByMinMax ()
    {
        Log.d("step", "1");
        Integer min = parseInt(et_low.getText().toString());
        Log.d("step", "2");
        Integer max = parseInt(et_high.getText().toString());

        Log.d("step", "3");
        ArrayList<Integer> integerArrayList = new ArrayList<>();
        Log.d("step", "4");
        ArrayList<String> stringDisplay = new ArrayList<>();
        Log.d("step", "5");
        for (int i = 0; i < scoreArrayList.size(); i++)
            integerArrayList.add(scoreArrayList.get(i).getRemainingScore());
        Log.d("step", "6");
        integerArrayList.sort(Integer::compareTo);
        Log.d("step", "7");

        for (int i = 0; i < integerArrayList.size(); i++)
        {
            Log.d("step", "8" + integerArrayList.get(i) + " " + min + " " + max);
            if (integerArrayList.get(i) <= max && integerArrayList.get(i) >= min)
            {
                Log.d("step", "9");
                for (int j = 0; j < scoreArrayList.size(); j++)
                {
                    Log.d("step", "10");
                    if (integerArrayList.get(i) == scoreArrayList.get(j).getRemainingScore())
                        stringDisplay.add(scoreArrayList.get(j).getEmail() + ":  " + integerArrayList.get(i));
                }
            }
        }
        Log.d("step", "11");
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, stringDisplay);
//        Log.d("step", "8");
        Log.d("step", "12");
        lv.setAdapter(adapter);
    }
    private void sortByUsernName(int num) //temp
    {
//        Log.d("step", "1");
        ArrayList<Integer> intSorted = new ArrayList<>();
        ArrayList<String> stringDisplay = new ArrayList<>();
//        Log.d("step", "2");
        User selectedUser = userArrayList.get(num);
//        Log.d("step", "3");
        for (int i = 0; i < scoreArrayList.size(); i++)
        {
//            Log.d("step", "4");
            if (Objects.equals(scoreArrayList.get(i).getEmail(), selectedUser.getEmail()));
//            Log.d("step", "5");
            intSorted.add(scoreArrayList.get(i).getRemainingScore());
        }
//        Log.d("step", "6");
        intSorted.sort(Integer::compareTo);
//        Log.d("step", "7");

        for (int i = 0; i < intSorted.size(); i++)
        {
            stringDisplay.add(selectedUser.getEmail() + ":  " + intSorted.get(i));
        }


        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, stringDisplay);
//        Log.d("step", "8");
        lv.setAdapter(adapter);
//        Log.d("step", "9");
    }
}
