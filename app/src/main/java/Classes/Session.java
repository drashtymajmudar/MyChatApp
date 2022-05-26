package Classes;
import android.content.Context;
import android.content.SharedPreferences;

import com.google.gson.Gson;

public class Session {
    SharedPreferences sharedPreferences;
    SharedPreferences.Editor editor;
    String SHARED_PREF_NAME="session";
    String SESSION_KEY="session_user";
    Gson gsonObj;
    String jsonObj;

    public Session(Context context, User user){
        sharedPreferences=context.getSharedPreferences(SHARED_PREF_NAME,Context.MODE_PRIVATE);
        editor=sharedPreferences.edit();
        gsonObj=new Gson();
        jsonObj="";

    }

    public void saveSession(User user){
        jsonObj=gsonObj.toJson(user);
        editor.putString(SESSION_KEY,jsonObj).commit();
    }

    public User getSession(){
        gsonObj=new Gson();
        jsonObj=sharedPreferences.getString("User","");
        return gsonObj.fromJson(jsonObj,User.class);
    }

    public void removeSession(){
        editor.putString(SESSION_KEY,"-1").commit();
    }
}
