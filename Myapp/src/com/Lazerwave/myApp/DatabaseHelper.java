package com.Lazerwave.myApp;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.database.Cursor;
import android.content.ContentValues;
import android.widget.Toast;



public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "Lazerwave_database";
    private static final int DATABASE_VERSION = 1;

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE Register_db (id INTEGER PRIMARY KEY AUTOINCREMENT, email TEXT UNIQUE, password TEXT,Date TIMESTAMP DEFAULT CURRENT_TIMESTAMP)");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        // Handle database upgrades
    }
    
    //FUNCTION TO CHECK USER DETAILS 
    
public boolean checkUser(String email, String password) {
    SQLiteDatabase db = this.getWritableDatabase();
    Cursor cursor = db.rawQuery("SELECT * FROM Register_db WHERE email=? AND password=?", new String[]{email, password});
    boolean exists = cursor.moveToFirst();
    cursor.close();
    db.close();
    return exists;
}
    public boolean checkEmailExist(String email) {
    SQLiteDatabase db = this.getWritableDatabase();
    Cursor cursor = db.rawQuery("SELECT * FROM Register_db WHERE email=?", new String[]{email});
    boolean exists = cursor.moveToFirst();
    cursor.close();
    db.close();
    return exists;
}
    
    //FUNCTION TO REGISTER USER//
    public void registerUser(Context context,String email,String password){
        SQLiteDatabase db = this.getWritableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM Register_db WHERE email=?", new String []{email});
        
        if(cursor.moveToFirst()){
            //USER ALREADY EXIST//
            Toast.makeText(context, "User already exist",Toast.LENGTH_SHORT).show();
        }else{
        ContentValues contentValues = new ContentValues();
        contentValues.put("email",email);
        contentValues.put("password",password);
        db.insert("Register_db",null,contentValues);
            Toast.makeText(context, "Registration successful",Toast.LENGTH_SHORT).show();
            
        }
        
        cursor.close();
        db.close();
    }
    
    
}