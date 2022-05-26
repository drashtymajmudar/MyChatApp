package com.example.mychatapp;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;
import android.widget.Toast;

import androidx.annotation.Nullable;

import Classes.User;

public class ContactDatabaseHelper extends SQLiteOpenHelper {
    public static String DBNAME="InstantMessaging";
    public static int version=1;
    Context context;

    public ContactDatabaseHelper(@Nullable Context context) {
        super(context, DBNAME, null, version);
        this.context=context;
    }


    @Override
    public void onCreate(SQLiteDatabase sqLiteDatabase) {
        try
        {
            String query="create table Contacts(firstName TEXT, lastName TEXT, phone TEXT)";
            sqLiteDatabase.execSQL(query);
            Toast.makeText(context,"table created",Toast.LENGTH_LONG).show();
        }
        catch(Exception e)
        {
            Log.e("","table not created");
        }
    }

    @Override
    public void onUpgrade(SQLiteDatabase sqLiteDatabase, int i, int i1) {

    }

    public boolean insertData(User user)
    {

        try
        {

            SQLiteDatabase DB = this.getWritableDatabase();

            ContentValues contentValues = new ContentValues();
            contentValues.put("firstName", user.getFirstName());
            contentValues.put("lastName", user.getLastName());
            contentValues.put("phone", user.getPhone());
            contentValues.put("password", "");

            long result=DB.insert("Contacts", null, contentValues);
            if(result==-1){
                return false;
            }else{
                return true;
            }
        }
        catch(Exception e)
        {
            Log.e("","record not created");
            return false;
        }

    }


}
