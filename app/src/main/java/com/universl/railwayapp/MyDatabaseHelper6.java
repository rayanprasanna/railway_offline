package com.universl.railwayapp;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.widget.Toast;

import androidx.annotation.Nullable;

public class MyDatabaseHelper6 extends SQLiteOpenHelper {
    private Context context;
    public static final String DATABASE_NAME = "Train4.db";
    public static final String DATABASE_PATH = "/data/data/com.universl.railwayapp/databases/";
    private static final String TABLE_NAME = "railway_station4";
    private static final String COLUMN_FROM = "comes";
    private static final String COLUMN_TO = "goes";
    private static final String COLUMN_1AFC = "classAFC1";
    private static final String COLUMN_1Berth = "classBerth1";
    private static final String COLUMN_2 = "class2";
    private static final String COLUMN_3 = "class3";
    private static final String COLUMN_TYPE = "type";
    private static final String COLUMN_RESERVED = "reserved";
    private SQLiteDatabase db;

    public MyDatabaseHelper6(@Nullable Context context) {
        super(context, DATABASE_NAME, null, 1);
        this.context = context;
    }

    @Override
    public void onCreate(SQLiteDatabase db) {

    }

    /*private void createDB(){
        boolean dbExist = DBExists();
        if(!dbExist){
            this.getReadableDatabase();
            copyDBFromResource();
        }
    }

    private boolean DBExists(){
        SQLiteDatabase db = null;
        try{
            String databasePath = DATABASE_PATH + DATABASE_NAME;
            db = SQLiteDatabase.openDatabase(databasePath, null, SQLiteDatabase.OPEN_READWRITE);
            db.setLocale(Locale.getDefault());
            db.setLockingEnabled(true);
            db.setVersion(1);
        }catch(SQLiteException e){
            Log.e("SqlHelper", "database not found");
        }
        if(db != null){
            db.close();
        }
        return db != null;
    }

    private void copyDBFromResource(){
        InputStream inputStream = null;
        OutputStream outStream = null;
        String dbFilePath = DATABASE_PATH + DATABASE_NAME;
        try{
            assert context != null;
            AssetManager assetManager = context.getAssets();
            inputStream = assetManager.open(DATABASE_NAME);
            outStream = Files.newOutputStream(Paths.get(dbFilePath));
            byte[] buffer = new byte[1024];
            int length;
            while((length = inputStream.read(buffer)) > 0){
                outStream.write(buffer, 0, length);
            }
            outStream.flush();
            outStream.close();
            inputStream.close();
        }catch(IOException e){
            throw new Error("Problem copying database from resource file.");
        }
    }*/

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

    void addStation(String from, String to, String afc1, String berth1, String class2, String class3, String type, String reserved){
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put(COLUMN_FROM, from);
        cv.put(COLUMN_TO, to);
        cv.put(COLUMN_1AFC, afc1);
        cv.put(COLUMN_1Berth, berth1);
        cv.put(COLUMN_2, class2);
        cv.put(COLUMN_3, class3);
        cv.put(COLUMN_TYPE, type);
        cv.put(COLUMN_RESERVED, reserved);
        long result = db.insert(TABLE_NAME, null, cv);
        if(result == -1){
            Toast.makeText(context, "Failed", Toast.LENGTH_SHORT).show();
        }else{
            //Toast.makeText(context, "Added Successfully!", Toast.LENGTH_SHORT).show();
        }
    }

    Cursor readAllData(String start, String end, String type, String reserve){
        /*String query = "SELECT * FROM " + TABLE_NAME + " WHERE " + COLUMN_FROM + " = " + "'" + start + "'" + " AND " + COLUMN_TO + " = " + "'" + end + "'" + " AND " + COLUMN_TYPE + " = " + "'" + type + "'" + " AND " + COLUMN_RESERVED + " = " + "'" + reserve + "'";
        System.out.println(query);

        Cursor cursor = null;
        SQLiteDatabase db = this.getReadableDatabase();
        if(db != null){
            cursor = db.rawQuery(query, null);
        }
        return cursor;*/
        openDatabase();
        return db.rawQuery("SELECT * FROM " + TABLE_NAME + " WHERE " + COLUMN_FROM + " = " + "'" + start + "'" + " AND " + COLUMN_TO + " = " + "'" + end + "'" + " AND " + COLUMN_TYPE + " = " + "'" + type + "'" + " AND " + COLUMN_RESERVED + " = " + "'" + reserve + "'", null);
    }

    Cursor readAllData1(String start, String end, String type, String reserve){
        /*String query = "SELECT * FROM " + TABLE_NAME + " WHERE " + COLUMN_FROM + " = " + "'" + end + "'" + " AND " + COLUMN_TO + " = " + "'" + start + "'" + " AND " + COLUMN_TYPE + " = " + "'" + type + "'" + " AND " + COLUMN_RESERVED + " = " + "'" + reserve + "'";
        System.out.println(query);

        Cursor cursor = null;
        SQLiteDatabase db = this.getReadableDatabase();
        if(db != null){
            cursor = db.rawQuery(query, null);
        }
        return cursor;*/
        openDatabase();
        return db.rawQuery("SELECT * FROM " + TABLE_NAME + " WHERE " + COLUMN_FROM + " = " + "'" + end + "'" + " AND " + COLUMN_TO + " = " + "'" + start + "'" + " AND " + COLUMN_TYPE + " = " + "'" + type + "'" + " AND " + COLUMN_RESERVED + " = " + "'" + reserve + "'", null);
    }

    void deleteAll(){
        SQLiteDatabase db = this.getWritableDatabase();
        db.execSQL("DELETE FROM " + TABLE_NAME);
    }
}