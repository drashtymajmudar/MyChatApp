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

public class UserDatabaseHelper extends SQLiteOpenHelper {
    public static String DBNAME="InstantMessaging";
    public static int version=1;
    Context context;

    public UserDatabaseHelper(@Nullable Context context) {
        super(context, DBNAME, null, version);
        this.context=context;
    }

    @Override
    public void onCreate(SQLiteDatabase sqLiteDatabase) {
        try
        {
            String query="create table User(firstName TEXT, lastName TEXT, phone TEXT,password TEXT)";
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
            contentValues.put("password", user.getPassword());

            long result=DB.insert("User", null, contentValues);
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

    public User loginCheck(User user) {
        User user1 = null;
        try {

            SQLiteDatabase db = getWritableDatabase();
            Cursor cursor = db.rawQuery("Select firstName,lastName,phone from User where phone=? and password=?", new String[]{user.getPhone(), user.getPassword()});
            int count = cursor.getCount();

            if (count > 0) {
                user1 = new User();
                if (cursor.moveToFirst()) {
                    do {
                        user1.setFirstName(cursor.getString(0));
                        user1.setLastName(cursor.getString(1));
                        user1.setPhone(cursor.getString(2));
                    } while (cursor.moveToNext());
                }
            } else {
                return null;
            }
            cursor.close();
        } catch (Exception e) {
            Log.e("", "login error");

        }
        return user1;
    }
}
