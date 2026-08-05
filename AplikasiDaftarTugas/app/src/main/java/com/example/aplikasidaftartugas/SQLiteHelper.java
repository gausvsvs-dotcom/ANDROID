package com.example.aplikasidaftartugas;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;
import java.util.HashMap;

public class SQLiteHelper extends SQLiteOpenHelper {

    // Nama database
    private static final String DATABASE_NAME = "database_tugas.db";

    // Versi database
    private static final int DATABASE_VERSION = 2;

    // Nama tabel
    private static final String TABLE_TUGAS = "tabel_tugas";

    // Nama kolom
    private static final String COLUMN_ID = "id_tugas";
    private static final String COLUMN_JUDUL = "judul_tugas";
    private static final String COLUMN_DEADLINE = "deadline";
    private static final String COLUMN_STATUS = "status";

    // Query membuat tabel
    private static final String CREATE_TABLE =
            "CREATE TABLE " + TABLE_TUGAS + " (" +
                    COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    COLUMN_JUDUL + " TEXT NOT NULL, " +
                    COLUMN_DEADLINE + " TEXT NOT NULL, " +
                    COLUMN_STATUS + " TEXT NOT NULL" +
                    ");";

    public SQLiteHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL(CREATE_TABLE);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_TUGAS);
        onCreate(db);
    }

    // ==========================
    // CREATE (Insert Data)
    // ==========================
    public long tambahTugas(String judul, String deadline, String status) {
        SQLiteDatabase db = this.getWritableDatabase();

        ContentValues values = new ContentValues();
        values.put(COLUMN_JUDUL, judul);
        values.put(COLUMN_DEADLINE, deadline);
        values.put(COLUMN_STATUS, status);

        long result = db.insert(TABLE_TUGAS, null, values);
        db.close();

        return result;
    }
    // ==========================
    // READ (Tampil Data)
    // ==========================
    public ArrayList<HashMap<String,String>> tampilData() {
        SQLiteDatabase db = this.getReadableDatabase();
        ArrayList<HashMap<String, String>> daftarTugas = new ArrayList<>();
        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_TUGAS, null);

        if (cursor.moveToFirst()) {
            do {
                HashMap<String, String> map = new HashMap<>();

                map.put(COLUMN_ID, cursor.getString(0));
                map.put(COLUMN_JUDUL, cursor.getString(1));
                map.put(COLUMN_DEADLINE, cursor.getString(2));
                map.put(COLUMN_STATUS, cursor.getString(3));

                daftarTugas.add(map);

            } while (cursor.moveToNext());
        }

        cursor.close();
        db.close();

        return daftarTugas;
    }
    public ArrayList<HashMap<String, String>> cariData(String keyword) {

        SQLiteDatabase db = this.getReadableDatabase();
        ArrayList<HashMap<String, String>> daftarTugas = new ArrayList<>();

        Cursor cursor = db.rawQuery(
                "SELECT * FROM " + TABLE_TUGAS +
                        " WHERE " + COLUMN_JUDUL + " LIKE ?",
                new String[]{"%" + keyword + "%"}
        );

        if (cursor.moveToFirst()) {
            do {
                HashMap<String, String> map = new HashMap<>();

                map.put(COLUMN_ID, cursor.getString(0));
                map.put(COLUMN_JUDUL, cursor.getString(1));
                map.put(COLUMN_DEADLINE, cursor.getString(2));
                map.put(COLUMN_STATUS, cursor.getString(3));

                daftarTugas.add(map);

            } while (cursor.moveToNext());
        }

        cursor.close();
        db.close();

        return daftarTugas;
    }
    // ==========================
    // UPDATE (Edit Data)
    // ==========================
    public int editData(String id, String judul, String deadline, String status) {

        SQLiteDatabase db = this.getWritableDatabase();

        ContentValues values = new ContentValues();
        values.put(COLUMN_JUDUL, judul);
        values.put(COLUMN_DEADLINE, deadline);
        values.put(COLUMN_STATUS, status);

        int result = db.update(
                TABLE_TUGAS,
                values,
                COLUMN_ID + "=?",
                new String[]{id}
        );

        db.close();

        return result;
    }
    // ==========================
    // DELETE (Hapus Data)
    // ==========================
    public int hapusData(String id) {

        SQLiteDatabase db = this.getWritableDatabase();

        int result = db.delete(
                TABLE_TUGAS,
                COLUMN_ID + "=?",
                new String[]{id}
        );

        db.close();

        return result;
    }
}