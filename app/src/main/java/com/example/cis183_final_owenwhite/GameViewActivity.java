package com.example.cis183_final_owenwhite;

import static android.view.View.INVISIBLE;
import static android.view.View.VISIBLE;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.Random;
import java.util.concurrent.TimeUnit;

//=========================================================
//IMPORTANT NOTE
//the button names are indexed
//call a function to get an array list of buttons
//=========================================================







public class GameViewActivity extends AppCompatActivity {

    private static final int langthOfRollTimer = 5;
    private TextView tv_dieOne;
    private TextView tv_dieTwo;
    private TextView tv_scoreRemaining;
    private TextView tv_scoreToSpend;


    private ArrayList<Button> buttonArrayList;

    private Button btn_roll;
    private Button btn_back;
    private int dieOneValue;
    private int dieTwoValue;
    private int totalSpendValue;
    private int remainingScore;

    private DatabaseHelper databaseHelper;

    private ArrayList<Boolean> isActive;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_game);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });




        setVariables();
        setMainButtonsOnClick();
    }

    private void setVariables()
    {
       setButtonsArrayList();
       tv_dieOne = findViewById(R.id.tv_game_v_dieOne);
       tv_dieTwo = findViewById(R.id.tv_game_v_dieTwo);
       tv_scoreRemaining = findViewById(R.id.tv_game_v_remainingAmount);
       tv_scoreToSpend = findViewById(R.id.tv_game_v_remainingSpend);
       btn_roll = findViewById(R.id.btn_game_v_roll);
       btn_back = findViewById(R.id.btn_game_v_back);

       remainingScore = 78;
       isActive = new ArrayList<>();

       databaseHelper = new DatabaseHelper(this);

       for (int i = 0; i < buttonArrayList.size(); i++)
           isActive.add(true);

       setValidInput();
    }

    private void setMainButtonsOnClick()
    {
        btn_roll.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                roll();
            }
        });
        btn_back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(GameViewActivity.this, MainActivity.class));
            }
        });
    }

    private void roll() {
        Random r = new Random();
        btn_roll.setEnabled(false);
        for (int i = 0; i < langthOfRollTimer; i++)
        {
//            Log.d("ROLL DISPLAY ", i + "step1");
            tv_dieOne.setText((r.nextInt(6) + 1) + "");
//            Log.d("ROLL DISPLAY ", i + "step2");
            tv_dieTwo.setText((r.nextInt(6) + 1) + "");
//            Log.d("ROLL DISPLAY ", i + "step3");
//            try {
//                TimeUnit.MILLISECONDS.sleep(1000);
//            } catch (InterruptedException e) {
//                throw new RuntimeException(e);
//            }
//            Log.d("ROLL DISPLAY ", i + "step4");
        }
        dieOneValue = r.nextInt(6) + 1;
        dieTwoValue = r.nextInt(6) + 1;
        totalSpendValue = dieOneValue + dieTwoValue;

        tv_dieOne.setText(dieOneValue + "");
        tv_dieTwo.setText(dieTwoValue + "");
        tv_scoreToSpend.setText(totalSpendValue + "");

        setValidInput();

    }

    private void setValidInput()
    {
        for (int i = 0; i < buttonArrayList.size(); i++)
        {
            if (i + 1 <= totalSpendValue)
                buttonArrayList.get(i).setEnabled(true);
            else
                buttonArrayList.get(i).setEnabled(false);
        }
        tv_scoreRemaining.setText(remainingScore + "");
        tv_scoreToSpend.setText(totalSpendValue + "");

    }
    private void eliminateNumber(int index )
    {
        Button btn = buttonArrayList.get(index);
        btn.setEnabled(false);
        btn.setVisibility(INVISIBLE);
    }



    private void respawnAllButtonsInGameSelect()
    {
        for (Button btn : buttonArrayList)
        {
            btn.setVisibility(VISIBLE);
        }
    }

    private void setButtonsArrayList()
    {
        ArrayList<Button> buttonArrayListToSend = new ArrayList<>();

        buttonArrayListToSend.add(findViewById(R.id.btn_game_v_0));
        buttonArrayListToSend.add(findViewById(R.id.btn_game_v_1));
        buttonArrayListToSend.add(findViewById(R.id.btn_game_v_2));
        buttonArrayListToSend.add(findViewById(R.id.btn_game_v_3));
        buttonArrayListToSend.add(findViewById(R.id.btn_game_v_4));
        buttonArrayListToSend.add(findViewById(R.id.btn_game_v_5));
        buttonArrayListToSend.add(findViewById(R.id.btn_game_v_6));
        buttonArrayListToSend.add(findViewById(R.id.btn_game_v_7));
        buttonArrayListToSend.add(findViewById(R.id.btn_game_v_8));
        buttonArrayListToSend.add(findViewById(R.id.btn_game_v_9));
        buttonArrayListToSend.add(findViewById(R.id.btn_game_v_10));
        buttonArrayListToSend.add(findViewById(R.id.btn_game_v_11));

        buttonArrayList = buttonArrayListToSend;
        for (int i = 0; i < buttonArrayList.size(); i++)
        {
            setGameScoreButtonValues(buttonArrayList.get(i), i);
        }

    }

    private void setGameScoreButtonValues(Button btn, int index)
    {
        btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                gameScoreButtonClicked(index);
            }
        });
    }

    private void gameScoreButtonClicked(int index)
    {
        eliminateNumber(index);
        totalSpendValue -= index + 1;
        remainingScore -= index + 1;
        isActive.set(index, false);

        for (int i =0; i <isActive.size(); i++)
            Log.d("is active number", i +"" + isActive.get(i));


        if (remainingScore == 0)
            win();
        else if (totalSpendValue == 0)
            nextRound();
        else
            checkIfFailed();
    }

    private void nextRound()
    {
        btn_roll.setEnabled(true);
        setValidInput();



    }
    private void win()
    {
        btn_roll.setEnabled(false);
        tv_scoreRemaining.setText("YOU WON");
        Score saveScore = new Score(0, 0, SessionData.getSelectedUser().getEmail());
        databaseHelper.addScore(saveScore);
    }

    private void checkIfFailed()
    {
        boolean foundValidNumber = false;

        for (int i = 0; i < totalSpendValue; i++)
        {
            if (isActive.get(i))
                foundValidNumber = true;
        }


        if (foundValidNumber)
            setValidInput();
        else
        {
            setValidInput();
            tv_scoreRemaining.setText("END");
            Score saveScore = new Score(0, remainingScore, SessionData.getSelectedUser().getEmail());
            databaseHelper.addScore(saveScore);
        }
    }

}
