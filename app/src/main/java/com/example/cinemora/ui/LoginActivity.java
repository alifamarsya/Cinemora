package com.example.cinemora.ui; // Menentukan paket (folder) tempat file ini berada

// Import library yang dibutuhkan untuk UI, Intent, Database, dan Android Activity
import android.content.*;
import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import com.example.cinemora.R;
import com.example.cinemora.database.DatabaseHelper;

// Mendefinisikan kelas LoginActivity yang merupakan halaman utama saat aplikasi dijalankan
public class LoginActivity extends AppCompatActivity {

    // Deklarasi variabel untuk komponen input teks username dan password
    EditText etUser, etPass;
    // Deklarasi variabel untuk membantu interaksi dengan database SQLite
    DatabaseHelper db;

    @Override
    protected void onCreate(Bundle b){ // Fungsi yang pertama kali dijalankan saat Activity dibuat
        super.onCreate(b); // Memanggil fungsi dasar dari AppCompatActivity
        setContentView(R.layout.activity_login); // Menghubungkan file Java ini dengan layout XML activity_login

        // Inisialisasi komponen UI berdasarkan ID yang ada di file XML
        etUser = findViewById(R.id.etUsername); // Kotak input username
        etPass = findViewById(R.id.etPassword); // Kotak input password
        Button btnLogin = findViewById(R.id.btnLogin); // Tombol Login
        TextView btnReg = findViewById(R.id.btnToRegister); // Teks "Register" yang bisa diklik

        // Membuat objek baru dari DatabaseHelper untuk akses database
        db = new DatabaseHelper(this);

        // Menentukan aksi saat tombol Login diklik
        btnLogin.setOnClickListener(v->{
            // Mengambil teks dari input dan memanggil fungsi login di DatabaseHelper
            if(db.login(etUser.getText().toString(), etPass.getText().toString())){
                // Jika login berhasil (data cocok), buat perpindahan halaman (Intent) ke MainActivity
                Intent i = new Intent(this, MainActivity.class);
                // Mengirim data username ke halaman selanjutnya agar bisa ditampilkan
                i.putExtra("username", etUser.getText().toString());
                startActivity(i); // Memulai perpindahan halaman
            } else {
                // Jika login gagal, tampilkan pesan singkat (Toast)
                Toast.makeText(this,"Harus register dulu!",Toast.LENGTH_SHORT).show();
            }
        });

        // Menentukan aksi saat teks Register diklik
        btnReg.setOnClickListener(v->{
            // Berpindah ke halaman RegisterActivity
            startActivity(new Intent(this, RegisterActivity.class));
        });
    }
}
