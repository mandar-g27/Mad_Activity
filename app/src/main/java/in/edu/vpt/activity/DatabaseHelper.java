package in.edu.vpt.activity;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import java.util.ArrayList;
import java.util.List;

public class DatabaseHelper extends SQLiteOpenHelper {

    public static final String DATABASE_NAME = "Shoply.db";
    public static final int DATABASE_VERSION = 2;

    // Users table
    public static final String TABLE_USERS = "users";
    public static final String COL_USER_ID = "ID";
    public static final String COL_USER_NAME = "NAME";
    public static final String COL_USER_EMAIL = "EMAIL";
    public static final String COL_USER_PASSWORD = "PASSWORD";

    // Products table
    public static final String TABLE_PRODUCTS = "products";
    public static final String COL_PROD_ID = "ID";
    public static final String COL_PROD_NAME = "NAME";
    public static final String COL_PROD_PRICE = "PRICE";
    public static final String COL_PROD_RATING = "RATING";
    public static final String COL_PROD_CATEGORY = "CATEGORY";
    public static final String COL_PROD_IMAGE = "IMAGE_RES_NAME";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE " + TABLE_USERS + " (ID INTEGER PRIMARY KEY AUTOINCREMENT, NAME TEXT, EMAIL TEXT, PASSWORD TEXT)");
        db.execSQL("CREATE TABLE " + TABLE_PRODUCTS + " (ID INTEGER PRIMARY KEY AUTOINCREMENT, NAME TEXT, PRICE REAL, RATING REAL, CATEGORY TEXT, IMAGE_RES_NAME TEXT)");
        
        // Initial products
        insertInitialProducts(db);
    }

    private void insertInitialProducts(SQLiteDatabase db) {
        String[][] initialData = {
            {"Wireless Headphones", "199.00", "4.8", "Electronics", "headphone"},
            {"Pro Smartwatch", "249.00", "4.7", "Electronics", "smartwatch"},
            {"Earbuds", "129.00", "4.5", "Electronics", "headphone"},
            {"Fitness Tracker", "89.00", "4.3", "Electronics", "smartwatch"},
            {"Premium Watch", "499.00", "4.9", "Fashion", "smartwatch"}
        };

        for (String[] data : initialData) {
            ContentValues cv = new ContentValues();
            cv.put(COL_PROD_NAME, data[0]);
            cv.put(COL_PROD_PRICE, Double.parseDouble(data[1]));
            cv.put(COL_PROD_RATING, Float.parseFloat(data[2]));
            cv.put(COL_PROD_CATEGORY, data[3]);
            cv.put(COL_PROD_IMAGE, data[4]);
            db.insert(TABLE_PRODUCTS, null, cv);
        }
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_USERS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_PRODUCTS);
        onCreate(db);
    }

    public boolean addUser(String name, String email, String password) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put(COL_USER_NAME, name);
        contentValues.put(COL_USER_EMAIL, email);
        contentValues.put(COL_USER_PASSWORD, password);
        long result = db.insert(TABLE_USERS, null, contentValues);
        return result != -1;
    }

    public boolean checkUser(String email, String password) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_USERS + " WHERE EMAIL = ? AND PASSWORD = ?", new String[]{email, password});
        boolean exists = cursor.getCount() > 0;
        cursor.close();
        return exists;
    }

    public boolean isEmailExists(String email) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_USERS + " WHERE EMAIL = ?", new String[]{email});
        boolean exists = cursor.getCount() > 0;
        cursor.close();
        return exists;
    }

    public Cursor getUserData(String email) {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery("SELECT * FROM " + TABLE_USERS + " WHERE EMAIL = ?", new String[]{email});
    }

    public List<Product> getAllProducts(Context context) {
        List<Product> products = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_PRODUCTS, null);
        if (cursor.moveToFirst()) {
            do {
                String name = cursor.getString(cursor.getColumnIndexOrThrow(COL_PROD_NAME));
                double price = cursor.getDouble(cursor.getColumnIndexOrThrow(COL_PROD_PRICE));
                float rating = cursor.getFloat(cursor.getColumnIndexOrThrow(COL_PROD_RATING));
                String category = cursor.getString(cursor.getColumnIndexOrThrow(COL_PROD_CATEGORY));
                String imageName = cursor.getString(cursor.getColumnIndexOrThrow(COL_PROD_IMAGE));
                
                int resId = context.getResources().getIdentifier(imageName, "drawable", context.getPackageName());
                products.add(new Product(name, price, rating, resId, category));
            } while (cursor.moveToNext());
        }
        cursor.close();
        return products;
    }

    public List<Product> searchProducts(Context context, String query) {
        List<Product> products = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_PRODUCTS + " WHERE NAME LIKE ?", new String[]{"%" + query + "%"});
        if (cursor.moveToFirst()) {
            do {
                String name = cursor.getString(cursor.getColumnIndexOrThrow(COL_PROD_NAME));
                double price = cursor.getDouble(cursor.getColumnIndexOrThrow(COL_PROD_PRICE));
                float rating = cursor.getFloat(cursor.getColumnIndexOrThrow(COL_PROD_RATING));
                String category = cursor.getString(cursor.getColumnIndexOrThrow(COL_PROD_CATEGORY));
                String imageName = cursor.getString(cursor.getColumnIndexOrThrow(COL_PROD_IMAGE));
                
                int resId = context.getResources().getIdentifier(imageName, "drawable", context.getPackageName());
                products.add(new Product(name, price, rating, resId, category));
            } while (cursor.moveToNext());
        }
        cursor.close();
        return products;
    }

    public void clearAllData() {
        SQLiteDatabase db = this.getWritableDatabase();
        db.execSQL("DELETE FROM " + TABLE_USERS);
        db.execSQL("DELETE FROM " + TABLE_PRODUCTS);
        insertInitialProducts(db);
        db.close();
    }
}