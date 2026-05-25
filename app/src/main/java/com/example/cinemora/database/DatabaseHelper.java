package com.example.cinemora.database; // Paket tempat file database ini berada

// Import library Android untuk mengelola database SQLite
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.*;

// Kelas DatabaseHelper: Bertugas untuk membuat, mengupdate, dan mengelola data di database SQLite
public class DatabaseHelper extends SQLiteOpenHelper {

    // Konstruktor: Membuat database bernama 'cinemora.db' versi 1
    public DatabaseHelper(Context context) {
        super(context, "cinemora.db", null, 1);
    }

    // Fungsi onCreate: Dijalankan otomatis saat database pertama kali dibuat
    @Override
    public void onCreate(SQLiteDatabase db) {
        // Menjalankan perintah SQL untuk membuat tabel 'user' dengan kolom id, username, dan password
        db.execSQL("CREATE TABLE user(id INTEGER PRIMARY KEY AUTOINCREMENT, username TEXT, password TEXT)");
    }

    // Fungsi onUpgrade: Digunakan jika ada perubahan struktur tabel di versi database yang lebih baru
    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        // Kosong karena saat ini kita baru di versi 1
    }

    // Fungsi register: Digunakan untuk menyimpan data user baru ke dalam database
    public boolean register(String username, String password){
        SQLiteDatabase db = this.getWritableDatabase(); // Membuka database dalam mode 'tulis'
        ContentValues cv = new ContentValues(); // Penampung data (pasangan nama kolom dan nilainya)
        cv.put("username", username); // Mengisi kolom username
        cv.put("password", password); // Mengisi kolom password
        // Memasukkan data ke tabel 'user'. Jika berhasil (tidak -1), maka return true
        return db.insert("user", null, cv) != -1;
    }

    // Fungsi login: Digunakan untuk memvalidasi apakah username dan password ada di database
    public boolean login(String username, String password){
        SQLiteDatabase db = this.getReadableDatabase(); // Membuka database dalam mode 'baca'
        // Mencari baris data yang username dan password-nya cocok
        Cursor c = db.rawQuery("SELECT * FROM user WHERE username=? AND password=?", new String[]{username, password});
        // Jika hasil pencarian (jumlah baris) lebih dari 0, berarti user ditemukan
        return c.getCount() > 0;
    }

    // Fungsi updatePassword: Digunakan jika user ingin mengubah kata sandi mereka
    public boolean updatePassword(String username, String newPass){
        SQLiteDatabase db = this.getWritableDatabase(); // Membuka database dalam mode 'tulis'
        ContentValues cv = new ContentValues(); // Penampung data baru
        cv.put("password", newPass); // Mengisi nilai password yang baru
        // Mengupdate baris data berdasarkan username yang sesuai
        return db.update("user", cv, "username=?", new String[]{username}) > 0;
    }
}
