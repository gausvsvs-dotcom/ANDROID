package com.example.crud_sqlite;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;
import java.util.HashMap;

public class SQLiteHelper extends SQLiteOpenHelper {
    // Nama Database
    private static final String DATABASE_NAME = "database_pemain.db";
    // Versi Database
    private static final int DATABASE_VERSION = 2;
    // Nama Tabel
    private static final String TABLE_BIODATA = "tabel_biodata";
    // Nama Kolom
    private static final String COLUMN_ID = "id_biodata";
    private static final String COLUMN_NAMA = "nama";
    private static final String COLUMN_ALAMAT = "alamat";
    // Query Membuat Tabel
    private static final String CREATE_TABLE =
            "CREATE TABLE " + TABLE_BIODATA + " (" +
                    COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    COLUMN_NAMA + " TEXT NOT NULL, " +
                    COLUMN_ALAMAT + " TEXT NOT NULL" +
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
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_BIODATA);
        onCreate(db);
    }

    // CREATE / Tambah Data
    public long tambahBiodata(String nama, String alamat) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_NAMA, nama);
        values.put(COLUMN_ALAMAT, alamat);
        return db.insert(
                TABLE_BIODATA,
                null,
                values
        );
    }
    // READ / Tampil Semua Data
    public ArrayList<HashMap<String, String>> tampilSemuaBiodata() {
        ArrayList<HashMap<String, String>> dataBiodata = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery(
                "SELECT * FROM " + TABLE_BIODATA,
                null
        );
        if (cursor.moveToFirst()) {
            do {
                HashMap<String, String> biodata = new HashMap<>();
                biodata.put(
                        COLUMN_ID,
                        cursor.getString(
                                cursor.getColumnIndexOrThrow(COLUMN_ID)
                        )
                );
                biodata.put(
                        COLUMN_NAMA,
                        cursor.getString(
                                cursor.getColumnIndexOrThrow(COLUMN_NAMA)
                        )
                );
                biodata.put(
                        COLUMN_ALAMAT,
                        cursor.getString(
                                cursor.getColumnIndexOrThrow(COLUMN_ALAMAT)
                        )
                );
                dataBiodata.add(biodata);
            } while (cursor.moveToNext());
        }
        cursor.close();
        return dataBiodata;
    }
    // UPDATE / Ubah Data
    public int updateBiodata(int id, String nama, String alamat) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_NAMA, nama);
        values.put(COLUMN_ALAMAT, alamat);
        return db.update(
                TABLE_BIODATA,
                values,
                COLUMN_ID + "=?",
                new String[]{
                        String.valueOf(id)
                }
        );
    }
    // DELETE / Hapus Data
    public int hapusBiodata(int id) {
        SQLiteDatabase db = this.getWritableDatabase();
        return db.delete(
                TABLE_BIODATA,
                COLUMN_ID + "=?",
                new String[]{
                        String.valueOf(id)
                }
        );
    }
    // READ berdasarkan ID
    public HashMap<String, String> tampilBiodataBerdasarkanId(int id) {

        SQLiteDatabase db = this.getReadableDatabase();
        HashMap<String, String> biodata = new HashMap<>();
        Cursor cursor = db.query(
                TABLE_BIODATA,
                null,
                COLUMN_ID + "=?",
                new String[]{
                        String.valueOf(id)
                },
                null,
                null,
                null
        );

        if (cursor.moveToFirst()) {
            biodata.put(
                    COLUMN_ID,
                    cursor.getString(
                            cursor.getColumnIndexOrThrow(COLUMN_ID)
                    )
            );
            biodata.put(
                    COLUMN_NAMA,
                    cursor.getString(
                            cursor.getColumnIndexOrThrow(COLUMN_NAMA)
                    )
            );
            biodata.put(
                    COLUMN_ALAMAT,
                    cursor.getString(
                            cursor.getColumnIndexOrThrow(COLUMN_ALAMAT)
                    )
            );

        }
        cursor.close();
        return biodata;
    }
}