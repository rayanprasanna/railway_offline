package com.universl.railwayapp;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.widget.Toast;

import androidx.annotation.Nullable;

public class MyDatabaseHelper1 extends SQLiteOpenHelper {
    private Context context;
    public static final String DATABASE_NAME = "Train2.db";
    public static final String DATABASE_PATH = "/data/data/com.universl.railwayapp/databases/";
    private static final String TABLE_NAME = "railway_station2";
    private static final String COLUMN_FROM = "comes";
    private static final String COLUMN_TO = "goes";
    private static final String COLUMN_1 = "class1";
    private static final String COLUMN_2 = "class2";
    private static final String COLUMN_3 = "class3";
    private SQLiteDatabase db;

    public MyDatabaseHelper1(@Nullable Context context) {
        super(context, DATABASE_NAME, null, 1);
        this.context = context;
    }

    @Override
    public void onCreate(SQLiteDatabase db) {

    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_NAME);
        onCreate(db);
    }

    public void openDatabase(){
        String dbPath = context.getDatabasePath(DATABASE_NAME).getPath();
        if(db != null && db.isOpen()){
            return;
        }
        db = SQLiteDatabase.openDatabase(dbPath,null,SQLiteDatabase.OPEN_READWRITE);
    }

    public void closeDatabase(){
        if(db != null){
            db.close();
        }
    }

    void addStation(String from, String to, String class1, String class2, String class3){
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put(COLUMN_FROM, from);
        cv.put(COLUMN_TO, to);
        cv.put(COLUMN_1, class1);
        cv.put(COLUMN_2, class2);
        cv.put(COLUMN_3, class3);
        long result = db.insert(TABLE_NAME, null, cv);
        if(result == -1){
            Toast.makeText(context, "Failed", Toast.LENGTH_SHORT).show();
        }else{
            //Toast.makeText(context, "Added Successfully!", Toast.LENGTH_SHORT).show();
        }
    }

    Cursor readAllData(String start, String end){
        /*System.out.println(start + ", " + end);
        Cursor cursor = null;
        try{
            String query = "SELECT * FROM " + TABLE_NAME + " WHERE " + COLUMN_FROM + " = " + "'" + start + "'" + " AND " + COLUMN_TO + " = " + "'" + end + "'";

            SQLiteDatabase db = this.getReadableDatabase();
            if(db != null){
                cursor = db.rawQuery(query, null);
            }
        }catch (Exception e){
            Toast.makeText(context, String.valueOf(e), Toast.LENGTH_SHORT).show();
        }
        return cursor;*/
        openDatabase();
        return db.rawQuery("SELECT * FROM " + TABLE_NAME + " WHERE " + COLUMN_FROM + " = " + "'" + start + "'" + " AND " + COLUMN_TO + " = " + "'" + end + "'", null);
    }

    Cursor readAllData1(String start, String end){
        /*System.out.println(start + ", " + end);
        Cursor cursor = null;
        try{
            String query = "SELECT * FROM " + TABLE_NAME + " WHERE " + COLUMN_FROM + " = " + "'" + end + "'" + " AND " + COLUMN_TO + " = " + "'" + start + "'";

            SQLiteDatabase db = this.getReadableDatabase();
            if(db != null){
                cursor = db.rawQuery(query, null);
            }
        }catch (Exception e){
            Toast.makeText(context, (CharSequence) e, Toast.LENGTH_SHORT).show();
        }
        return cursor;*/
        openDatabase();
        return db.rawQuery("SELECT * FROM " + TABLE_NAME + " WHERE " + COLUMN_FROM + " = " + "'" + end + "'" + " AND " + COLUMN_TO + " = " + "'" + start + "'", null);
    }

    void deleteAll(){
        SQLiteDatabase db = this.getWritableDatabase();
        db.execSQL("DELETE FROM " + TABLE_NAME);
    }

}