package com.example.mychatapp;

import android.content.ContentValues;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;
import android.widget.Toast;

import androidx.annotation.Nullable;

import Classes.MessagesData;

public class ChatDatabaseHelper extends SQLiteOpenHelper {
    public static String DBNAME="InstantMessaging";
    public static int version=1;
    Context context;

    @Override
    public void onCreate(SQLiteDatabase sqLiteDatabase) {
        try
        {
            String query="create table Chats(senderPhone TEXT, recipientPhone TEXT, message TEXT)";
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

    public ChatDatabaseHelper(Context context) {
        super(context, DBNAME, null, version);
        this.context=context;
    }

    public boolean insertData(MessagesData data)
    {
        boolean result=false;
        try
        {
            SQLiteDatabase DB = this.getWritableDatabase();
            ContentValues contentValues = new ContentValues();
            contentValues.put("senderPhone", "");
            contentValues.put("recipientPhone", "");
            contentValues.put("message", "");
            contentValues.put("password", "");

            result=DB.insert("User", null, contentValues);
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
