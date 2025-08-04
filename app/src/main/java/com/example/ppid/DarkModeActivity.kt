package com.example.ppid

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.widget.ImageButton
import android.widget.ImageView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.preference.PreferenceFragmentCompat
import androidx.preference.SwitchPreferenceCompat

class DarkModeActivity : PreferenceFragmentCompat() {
    override fun onCreatePreferences(savedInstanceState: Bundle?, rootKey: String?) {
        setPreferencesFromResource(R.xml.preference, rootKey)





        val switchPref = findPreference<SwitchPreferenceCompat>("dark_mode")
        val sharedPref = requireActivity().getSharedPreferences("settings", Context.MODE_PRIVATE)

        // Ambil nilai sebelumnya dari SharedPreferences dan set posisi switch
        val isDark = sharedPref.getBoolean("dark_mode", false)
        switchPref?.isChecked = isDark

        // Saat switch dark mode diubah
        switchPref?.setOnPreferenceChangeListener { _, newValue ->
            val isChecked = newValue as Boolean

            // Simpan ke SharedPreferences
            sharedPref.edit().putBoolean("dark_mode", isChecked).apply()

            // Terapkan dark/light mode TANPA recreate
            AppCompatDelegate.setDefaultNightMode(
                if (isChecked) AppCompatDelegate.MODE_NIGHT_YES
                else AppCompatDelegate.MODE_NIGHT_NO
            )

            // Jangan panggil recreate() agar fragment tetap aktif
            true
        }
    }
}
