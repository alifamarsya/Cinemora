package com.example.cinemora.ui; // Paket tempat file ini berada

// Import library Android untuk Activity, Fragment, dan Navigasi
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import com.example.cinemora.R;
import com.google.android.material.bottomnavigation.BottomNavigationView;

// Kelas utama setelah login yang mengatur perpindahan antar Fragment (Halaman)
public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle b){ // Fungsi saat Activity pertama kali dibuat
        super.onCreate(b); // Memanggil fungsi dasar Android
        setContentView(R.layout.activity_main); // Menghubungkan ke layout utama (activity_main.xml)

        // Mencari komponen BottomNavigationView dari layout XML
        BottomNavigationView nav = findViewById(R.id.bottomNav);

        // Menampilkan HomeFragment secara otomatis saat pertama kali masuk ke aplikasi
        getSupportFragmentManager().beginTransaction()
                .replace(R.id.container, new HomeFragment()).commit();

        // Mengatur aksi (Listener) ketika salah satu menu di navigasi bawah diklik
        nav.setOnItemSelectedListener(i->{
            Fragment f = null; // Variabel penampung fragment yang akan ditampilkan

            // Jika yang diklik adalah menu Home
            if(i.getItemId()==R.id.menu_home) f = new HomeFragment();
            // Jika yang diklik adalah menu Explore
            if(i.getItemId()==R.id.menu_explore) f = new ExploreFragment();
            // Jika yang diklik adalah menu Account
            if(i.getItemId()==R.id.menu_account) f = new AccountFragment();

            // Melakukan proses penggantian fragment di dalam FrameLayout 'container'
            getSupportFragmentManager().beginTransaction()
                    .replace(R.id.container, f).commit();
            
            return true; // Menandakan bahwa klik menu berhasil ditangani
        });
    }
}
