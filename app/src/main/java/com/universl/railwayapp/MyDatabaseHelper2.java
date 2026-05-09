package com.universl.railwayapp;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.widget.Toast;

import androidx.annotation.Nullable;

public class MyDatabaseHelper2 extends SQLiteOpenHelper{
    private Context context;
    public static final String DATABASE_NAME = "Train.db";
    public static final String DATABASE_PATH = "/data/data/com.universl.railwayapp/databases/";
    private static final String TABLE_NAME = "railway_station";
    private static final String COLUMN_NAME = "name";
    private static final String COLUMN_FROM = "comes";
    private static final String COLUMN_TO = "goes";
    private static final String COLUMN_ARRIVE = "arrive";
    private static final String COLUMN_LEAVE = "leave";
    private static final String COLUMN_MONDAY = "monday";
    private static final String COLUMN_TUESDAY = "tuesday";
    private static final String COLUMN_WEDNESDAY = "wednesday";
    private static final String COLUMN_THURSDAY = "thursday";
    private static final String COLUMN_FRIDAY = "friday";
    private static final String COLUMN_SATURDAY = "saturday";
    private static final String COLUMN_SUNDAY = "sunday";
    private static final String COLUMN_NUM = "num";
    private static final String COLUMN_CLASS = "classes";
    private SQLiteDatabase db;

    public MyDatabaseHelper2(@Nullable Context context) {
        super(context, DATABASE_NAME, null, 1);
        this.context = context;
    }

    @Override
    public void onCreate(SQLiteDatabase db) {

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

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_NAME);
        onCreate(db);
    }

    void addStation(String name, String from, String to, String arrive, String leave, String monday, String tuesday, String wednesday, String thursday, String friday, String saturday, String sunday, String num, String classes){
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put(COLUMN_NAME, name);
        cv.put(COLUMN_FROM, from);
        cv.put(COLUMN_TO, to);
        cv.put(COLUMN_ARRIVE, arrive);
        cv.put(COLUMN_LEAVE, leave);
        cv.put(COLUMN_MONDAY, monday);
        cv.put(COLUMN_TUESDAY, tuesday);
        cv.put(COLUMN_WEDNESDAY, wednesday);
        cv.put(COLUMN_THURSDAY, thursday);
        cv.put(COLUMN_FRIDAY, friday);
        cv.put(COLUMN_SATURDAY, saturday);
        cv.put(COLUMN_SUNDAY, sunday);
        cv.put(COLUMN_NUM, num);
        cv.put(COLUMN_CLASS, classes);
        long result = db.insert(TABLE_NAME, null, cv);
        if(result == -1){
            Toast.makeText(context, "Failed", Toast.LENGTH_SHORT).show();
        }else{
            //Toast.makeText(context, "Added Successfully!", Toast.LENGTH_SHORT).show();
        }
    }

    Cursor readAllData3(String name){
        String query = "SELECT * FROM " + TABLE_NAME + " WHERE " + COLUMN_NAME + " = " + "'" + name + "'";

        Cursor cursor = null;
        SQLiteDatabase db = this.getReadableDatabase();
        if (db != null) {
            cursor = db.rawQuery(query, null);
        }
        return cursor;
    }

    Cursor readAllData(String start, String end, String day){
        /*Cursor cursor = null;
        try {
            String query = "SELECT * FROM " + TABLE_NAME + " WHERE " + COLUMN_NAME + " = " + "'" + start + "'" + " AND " + COLUMN_TO + " = " + "'" + end + "'" + " AND " + day + " = " + "'" + "Yes" + "'";

            SQLiteDatabase db = this.getReadableDatabase();
            if (db != null) {
                cursor = db.rawQuery(query, null);
            }
            return cursor;
        }catch (Exception e){
            Toast.makeText(context, String.valueOf(e), Toast.LENGTH_SHORT).show();
        }
        return cursor;*/
        openDatabase();
        return db.rawQuery("SELECT * FROM " + TABLE_NAME + " WHERE " + COLUMN_NAME + " = " + "'" + start + "'" + " AND " + COLUMN_TO + " = " + "'" + end + "'" + " AND " + day + " = " + "'" + "Yes" + "'", null);
    }

    Cursor readAllData1(String start, String end, String day){
        /*String query = "SELECT * FROM " + TABLE_NAME + " WHERE " + COLUMN_NAME + " = " + "'" + end + "'" + " AND " + COLUMN_FROM + " = " + "'" + start + "'" + " AND " + day + " = " + "'" + "Yes" + "'";

        Cursor cursor = null;
        SQLiteDatabase db = this.getReadableDatabase();
        if (db != null) {
            cursor = db.rawQuery(query, null);
        }
        return cursor;*/
        openDatabase();
        return db.rawQuery("SELECT * FROM " + TABLE_NAME + " WHERE " + COLUMN_NAME + " = " + "'" + end + "'" + " AND " + COLUMN_FROM + " = " + "'" + start + "'" + " AND " + day + " = " + "'" + "Yes" + "'", null);
    }

    Cursor readAllData2(String start, String day){
        /*String query = "SELECT * FROM " + TABLE_NAME + " WHERE " + COLUMN_NAME + " = " + "'" + start + "'" + " AND " + day + " = " + "'" + "Yes" + "'";

        Cursor cursor = null;
        SQLiteDatabase db = this.getReadableDatabase();
        if(db != null){
            cursor = db.rawQuery(query, null);
        }
        return cursor;*/
        openDatabase();
        return db.rawQuery("SELECT * FROM " + TABLE_NAME + " WHERE " + COLUMN_NAME + " = " + "'" + start + "'" + " AND " + day + " = " + "'" + "Yes" + "'", null);
    }

    void deleteAll(String name){
        SQLiteDatabase db = this.getWritableDatabase();
        db.execSQL("DELETE FROM " + TABLE_NAME + " WHERE " + COLUMN_NAME + " = " + "'" + name + "'");
    }

    void deleteAll1(String id){
        SQLiteDatabase db = this.getWritableDatabase();
        db.execSQL("DELETE FROM " + TABLE_NAME + " WHERE " + COLUMN_NUM + " = " + "'" + id + "'");
    }

}
