package com.example.notificationschedular;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
public class DatabaseHelper extends SQLiteOpenHelper {
    private static final String DATABASE_NAME = "notification.db";
    private static final int DATABASE_VERSION = 1;
    public DatabaseHelper(Context context){
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }
    @Override
    public void onCreate (SQLiteDatabase db){
        db.execSQL("CREATE TABLE notifications ("+" "+
                "id INTERGER PRIMARY KEY AUTOIncrement," +
        "title TEXT,"+
                "description TEXT," +
                "time LONG)");
    }
    @Override
    public void onUpgrade (SQLiteDatabase db, int OldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS notifications");
        onCreate(db);
    }
}
