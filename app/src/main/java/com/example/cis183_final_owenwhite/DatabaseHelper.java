package com.example.cis183_final_owenwhite;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;

import java.util.ArrayList;
import java.util.Objects;

public class DatabaseHelper extends SQLiteOpenHelper {
    private static final String database_name = "UserList.db";


    //USER
    private static final String USERS_TABLE = "USERS_TABLE";
    private static final String COLUM_USERS_EMAIL = "USERS_EMAIL";
    private static final String COLUM_USERS_FIRSTNAME = "USERS_FIRSTNAME";
    private static final String COLUM_USERS_LASTNAME = "USERS_LASTNAME";
    private static final String COLUM_USERS_PASSWORD = "USERS_PASSWORDS";

    //SCORE
    private static final String SCORES_TABLE = "SCORES_TABLE";
    private static final String COLUM_SCORES_ID = "SCORES_ID";
    private static final String COLUM_SCORES_SCORE = "SCORES_SCORE";
    private static final String COLUM_SCORES_EMAIL = "SCORES_EMAIL";



    public DatabaseHelper(Context c)
    {
        super(c, database_name, null, 9);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String comand = "CREATE TABLE " + USERS_TABLE + " (" + COLUM_USERS_EMAIL + " VARCHAR(50) PRIMARY KEY, " + COLUM_USERS_FIRSTNAME + " VARCHAR(50), " + COLUM_USERS_LASTNAME  + " VARCHAR(50), " + COLUM_USERS_PASSWORD + " VARCHAR(50));";
        db.execSQL(comand);
        comand = "CREATE TABLE " + SCORES_TABLE + " (" + COLUM_SCORES_ID + " INTEGER PRIMARY KEY AUTOiNCREMENT, " + COLUM_SCORES_SCORE + " INTEGER, " + COLUM_SCORES_EMAIL + " VARCHAR(50), FOREIGN KEY (" + COLUM_SCORES_EMAIL + ") REFERENCES " + USERS_TABLE + " (" + COLUM_USERS_EMAIL + "));";
        db.execSQL(comand);


        ContentValues usersCv = new ContentValues();
        usersCv.put(COLUM_USERS_EMAIL, "owenwhite0407@gmail.com");
        usersCv.put(COLUM_USERS_PASSWORD, "drPepper");
        usersCv.put(COLUM_USERS_FIRSTNAME, "owen");
        usersCv.put(COLUM_USERS_LASTNAME, "white");
        db.insert(USERS_TABLE, null, usersCv);

        usersCv.put(COLUM_USERS_EMAIL, "litlleLemonBee@hotmail.com");
        usersCv.put(COLUM_USERS_PASSWORD, "password");
        usersCv.put(COLUM_USERS_FIRSTNAME, "bee");
        usersCv.put(COLUM_USERS_LASTNAME, "liendo");
        db.insert(USERS_TABLE, null, usersCv);

        usersCv.put(COLUM_USERS_EMAIL, "ben@gmail.com");
        usersCv.put(COLUM_USERS_PASSWORD, "ben501st");
        usersCv.put(COLUM_USERS_FIRSTNAME, "ben");
        usersCv.put(COLUM_USERS_LASTNAME, "wilson");
        db.insert(USERS_TABLE, null, usersCv);

        usersCv.put(COLUM_USERS_EMAIL, "david@yahoo.com");
        usersCv.put(COLUM_USERS_PASSWORD, "pepsi");
        usersCv.put(COLUM_USERS_FIRSTNAME, "david");
        usersCv.put(COLUM_USERS_LASTNAME, "white");
        db.insert(USERS_TABLE, null, usersCv);


        usersCv.put(COLUM_USERS_EMAIL, "amy@protonmain.com");
        usersCv.put(COLUM_USERS_PASSWORD, "amyLuv18");
        usersCv.put(COLUM_USERS_FIRSTNAME, "amy");
        usersCv.put(COLUM_USERS_LASTNAME, "white");
        db.insert(USERS_TABLE, null, usersCv);


        ContentValues scoresCv = new ContentValues();
        scoresCv.put(COLUM_SCORES_EMAIL, "owenwhite0407@gmail.com");
        scoresCv.put(COLUM_SCORES_SCORE, 45);
        db.insert(SCORES_TABLE, null, scoresCv);

        scoresCv.put(COLUM_SCORES_EMAIL, "owenwhite0407@gmail.com");
        scoresCv.put(COLUM_SCORES_SCORE, 50);
        db.insert(SCORES_TABLE, null, scoresCv);

        scoresCv.put(COLUM_SCORES_EMAIL, "owenwhite0407@gmail.com");
        scoresCv.put(COLUM_SCORES_SCORE, 20);
        db.insert(SCORES_TABLE, null, scoresCv);

        scoresCv.put(COLUM_SCORES_EMAIL, "owenwhite0407@gmail.com");
        scoresCv.put(COLUM_SCORES_SCORE, 1);
        db.insert(SCORES_TABLE, null, scoresCv);

        scoresCv.put(COLUM_SCORES_EMAIL, "litlleLemonBee@hotmail.com");
        scoresCv.put(COLUM_SCORES_SCORE, 4);
        db.insert(SCORES_TABLE, null, scoresCv);

        scoresCv.put(COLUM_SCORES_EMAIL, "litlleLemonBee@hotmail.com");
        scoresCv.put(COLUM_SCORES_SCORE, 60);
        db.insert(SCORES_TABLE, null, scoresCv);

        scoresCv.put(COLUM_SCORES_EMAIL, "litlleLemonBee@hotmail.com");
        scoresCv.put(COLUM_SCORES_SCORE, 75);
        db.insert(SCORES_TABLE, null, scoresCv);

        scoresCv.put(COLUM_SCORES_EMAIL, "litlleLemonBee@hotmail.com");
        scoresCv.put(COLUM_SCORES_SCORE, 6);
        db.insert(SCORES_TABLE, null, scoresCv);

        scoresCv.put(COLUM_SCORES_EMAIL, "ben@gmail.com");
        scoresCv.put(COLUM_SCORES_SCORE, 45);
        db.insert(SCORES_TABLE, null, scoresCv);
        scoresCv.put(COLUM_SCORES_EMAIL, "ben@gmail.com");
        scoresCv.put(COLUM_SCORES_SCORE, 50);
        db.insert(SCORES_TABLE, null, scoresCv);
        scoresCv.put(COLUM_SCORES_EMAIL, "ben@gmail.com");
        scoresCv.put(COLUM_SCORES_SCORE, 51);
        db.insert(SCORES_TABLE, null, scoresCv);
        scoresCv.put(COLUM_SCORES_EMAIL, "ben@gmail.com");
        scoresCv.put(COLUM_SCORES_SCORE, 64);
        db.insert(SCORES_TABLE, null, scoresCv);

        scoresCv.put(COLUM_SCORES_EMAIL, "david@yahoo.com");
        scoresCv.put(COLUM_SCORES_SCORE, 34);
        db.insert(SCORES_TABLE, null, scoresCv);
        scoresCv.put(COLUM_SCORES_EMAIL, "david@yahoo.com");
        scoresCv.put(COLUM_SCORES_SCORE, 74);
        db.insert(SCORES_TABLE, null, scoresCv);
        scoresCv.put(COLUM_SCORES_EMAIL, "david@yahoo.com");
        scoresCv.put(COLUM_SCORES_SCORE, 24);
        db.insert(SCORES_TABLE, null, scoresCv);
        scoresCv.put(COLUM_SCORES_EMAIL, "david@yahoo.com");
        scoresCv.put(COLUM_SCORES_SCORE, 14);
        db.insert(SCORES_TABLE, null, scoresCv);

        scoresCv.put(COLUM_SCORES_EMAIL, "amy@protonmain.com");
        scoresCv.put(COLUM_SCORES_SCORE, 14);
        db.insert(SCORES_TABLE, null, scoresCv);
        scoresCv.put(COLUM_SCORES_EMAIL, "amy@protonmain.com");
        scoresCv.put(COLUM_SCORES_SCORE, 43);
        db.insert(SCORES_TABLE, null, scoresCv);
        scoresCv.put(COLUM_SCORES_EMAIL, "amy@protonmain.com");
        scoresCv.put(COLUM_SCORES_SCORE, 71);
        db.insert(SCORES_TABLE, null, scoresCv);
        scoresCv.put(COLUM_SCORES_EMAIL, "amy@protonmain.com");
        scoresCv.put(COLUM_SCORES_SCORE, 0);
        db.insert(SCORES_TABLE, null, scoresCv);
        scoresCv.put(COLUM_SCORES_EMAIL, "amy@protonmain.com");
        scoresCv.put(COLUM_SCORES_SCORE, 52);
        db.insert(SCORES_TABLE, null, scoresCv);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + SCORES_TABLE);
        db.execSQL("DROP TABLE IF EXISTS " + USERS_TABLE);
        onCreate(db);
    }

    public boolean addUser(User user)
    {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor userCursor = db.rawQuery("SELECT * FROM " + USERS_TABLE, null);

        while (userCursor.moveToNext())
        {
            String emailInDb = userCursor.getString(0);
            if (Objects.equals(emailInDb, user.getEmail()))
            {
                userCursor.close();
                return false;
            }
        }
        db.close();
        userCursor.close();
        db = this.getWritableDatabase();

        ContentValues cv = new ContentValues();

        cv.put(COLUM_USERS_EMAIL, user.getEmail());
        cv.put(COLUM_USERS_FIRSTNAME, user.getFirstName());
        cv.put(COLUM_USERS_LASTNAME, user.getLastName());
        cv.put(COLUM_USERS_PASSWORD, user.getPassword());

        db.insert(USERS_TABLE, null, cv);
        db.close();
        return true;
    }

    public void addScore(Score score)
    {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();

        cv.put(COLUM_SCORES_EMAIL, score.getEmail());
        cv.put(COLUM_SCORES_SCORE, score.getRemainingScore());

        db.insert(SCORES_TABLE, null, cv);
        db.close();
    }

    public User getUser (String email)
    {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + USERS_TABLE + " WHERE " + COLUM_USERS_EMAIL + "='" + email + "'", null);
        User user;
        if (cursor.moveToFirst())
            user = new User(cursor.getString(0), cursor.getString(1), cursor.getString(2), cursor.getString(3));
        else
            user = new User(null, null, null, null);

        cursor.close();
        return user;
    }


    public ArrayList<User> getUsersArrayList()
    {
        ArrayList<User> usersList = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + USERS_TABLE, null);
        while (cursor.moveToNext())
        {

            String email = cursor.getString(0);
            String firstName = cursor.getString(1);
            String lastName = cursor.getString(2);
            String password = cursor.getString(3);
            User userToSave = new User(email, firstName, lastName, password);
            usersList.add(userToSave);
        }
        cursor.close();
        db.close();
        return usersList;
    }

    public ArrayList<Score> getScoreArrayList()
    {
        ArrayList<Score> scoreArrayList = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + SCORES_TABLE, null);
        while (cursor.moveToNext())
        {
            int id = cursor.getInt(0);
            int remainingScore = cursor.getInt(1);
            String email = cursor.getString(2);
            Score scoreToSave = new Score(id, remainingScore, email);
            scoreArrayList.add(scoreToSave);
        }
        cursor.close();
        db.close();
        return scoreArrayList;
    }

    public boolean verifyUserSignIn(String username, String password)
    {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + USERS_TABLE, null);

        while (cursor.moveToNext())
        {
            String foundUsername = cursor.getString(0);
            String foundPassword = cursor.getString(3);

            if (Objects.equals(foundUsername, username) && Objects.equals(foundPassword, password))
            {
                Log.d("verify username and password", "valid");
                cursor.close();
                return true;
            }
        }
        Log.d("verify username and password", "inValid " + username + " " + password);
        cursor.close();
        return false;
    }

    public void logAllUsers()
    {
        ArrayList<User> users =  getUsersArrayList();

        for (User user : users)
        {
            Log.d("USER NAME AND PASS WORD", user.getEmail() + "   " + user.getPassword());
        }
    }
    public void logAllScores ()
    {
        ArrayList<Score> scoreArrayList = getScoreArrayList();
        for (Score score: scoreArrayList)
        {
            Log.d("ALL SCORES", "ID " + score.getId() + " EMAIL " + score.getEmail() + " SCORE " + score.getRemainingScore());
        }
    }
}
