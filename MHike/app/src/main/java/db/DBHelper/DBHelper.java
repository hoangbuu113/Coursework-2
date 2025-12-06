package com.example.mhike.db;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.database.Cursor;
import android.content.ContentValues;

import com.example.mhike.model.Hike;
import com.example.mhike.model.Observation;

import java.util.ArrayList;
import java.util.List;

public class DBHelper extends SQLiteOpenHelper {

    private static final String DB_NAME = "mhike.db";
    private static final int DB_VERSION = 1;

    public DBHelper(Context context) {
        super(context, DB_NAME, null, DB_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL(
                "CREATE TABLE hikes(" +
                        "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                        "name TEXT NOT NULL," +
                        "location TEXT NOT NULL," +
                        "date TEXT NOT NULL," +
                        "parking INTEGER NOT NULL," +
                        "length_km REAL NOT NULL," +
                        "difficulty TEXT NOT NULL," +
                        "description TEXT," +
                        "max_hikers INTEGER," +
                        "has_viewpoint INTEGER)"
        );

        db.execSQL(
                "CREATE TABLE observations(" +
                        "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                        "hike_id INTEGER NOT NULL," +
                        "title TEXT NOT NULL," +
                        "time TEXT NOT NULL," +
                        "comments TEXT," +
                        "FOREIGN KEY(hike_id) REFERENCES hikes(id))"
        );
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS observations");
        db.execSQL("DROP TABLE IF EXISTS hikes");
        onCreate(db);
    }

    // ===== HIKES CRUD =====

    public long insertHike(Hike hike) {
        SQLiteDatabase db = getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("name", hike.getName());
        values.put("location", hike.getLocation());
        values.put("date", hike.getDate());
        values.put("parking", hike.isParking() ? 1 : 0);
        values.put("length_km", hike.getLengthKm());
        values.put("difficulty", hike.getDifficulty());
        values.put("description", hike.getDescription());
        values.put("max_hikers", hike.getMaxHikers());
        values.put("has_viewpoint", hike.isHasViewpoint() ? 1 : 0);
        return db.insert("hikes", null, values);
    }

    public List<Hike> getAllHikes() {
        List<Hike> list = new ArrayList<>();
        SQLiteDatabase db = getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM hikes ORDER BY date DESC", null);
        if (cursor.moveToFirst()) {
            do {
                Hike h = new Hike(
                        cursor.getLong(0),              // id
                        cursor.getString(1),            // name
                        cursor.getString(2),            // location
                        cursor.getString(3),            // date
                        cursor.getInt(4) == 1,          // parking
                        cursor.getDouble(5),            // length_km
                        cursor.getString(6),            // difficulty
                        cursor.getString(7),            // description
                        cursor.getInt(8),               // max_hikers
                        cursor.getInt(9) == 1           // has_viewpoint
                );
                list.add(h);
            } while (cursor.moveToNext());
        }
        cursor.close();
        return list;
    }

    public int updateHike(Hike hike) {
        SQLiteDatabase db = getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("name", hike.getName());
        values.put("location", hike.getLocation());
        values.put("date", hike.getDate());
        values.put("parking", hike.isParking() ? 1 : 0);
        values.put("length_km", hike.getLengthKm());
        values.put("difficulty", hike.getDifficulty());
        values.put("description", hike.getDescription());
        values.put("max_hikers", hike.getMaxHikers());
        values.put("has_viewpoint", hike.isHasViewpoint() ? 1 : 0);
        return db.update("hikes", values, "id=?", new String[]{String.valueOf(hike.getId())});
    }

    public void deleteHike(long id) {
        SQLiteDatabase db = getWritableDatabase();
        // Xóa observation trước để đảm bảo toàn vẹn dữ liệu
        db.delete("observations", "hike_id=?", new String[]{String.valueOf(id)});
        db.delete("hikes", "id=?", new String[]{String.valueOf(id)});
    }

    public void deleteAll() {
        SQLiteDatabase db = getWritableDatabase();
        db.execSQL("DELETE FROM observations");
        db.execSQL("DELETE FROM hikes");
    }

    // ===== OBSERVATIONS CRUD =====

    public long insertObservation(Observation obs) {
        SQLiteDatabase db = getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("hike_id", obs.getHikeId());
        values.put("title", obs.getTitle());
        values.put("time", obs.getTime());
        values.put("comments", obs.getComments());
        return db.insert("observations", null, values);
    }

    public List<Observation> getObservations(long hikeId) {
        List<Observation> list = new ArrayList<>();
        SQLiteDatabase db = getReadableDatabase();
        Cursor cursor = db.rawQuery(
                "SELECT * FROM observations WHERE hike_id=? ORDER BY time DESC",
                new String[]{String.valueOf(hikeId)}
        );
        if (cursor.moveToFirst()) {
            do {
                Observation o = new Observation(
                        cursor.getLong(0),
                        cursor.getLong(1),
                        cursor.getString(2),
                        cursor.getString(3),
                        cursor.getString(4)
                );
                list.add(o);
            } while (cursor.moveToNext());
        }
        cursor.close();
        return list;
    }

    public void deleteObservation(long id) {
        SQLiteDatabase db = getWritableDatabase();
        db.delete("observations", "id=?", new String[]{String.valueOf(id)});
    }
}
