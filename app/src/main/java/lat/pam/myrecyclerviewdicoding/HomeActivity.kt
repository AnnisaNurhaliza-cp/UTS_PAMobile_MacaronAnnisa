package lat.pam.myrecyclerviewdicoding

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import lat.pam.myrecyclerviewdicoding.adapter.MacaronAdapter
import lat.pam.myrecyclerviewdicoding.model.Macaron

class HomeActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)

        // Temukan RecyclerView dari layout
        val rvMacarons = findViewById<RecyclerView>(R.id.rvMacarons)
        rvMacarons.layoutManager = LinearLayoutManager(this)

        // Daftar macaron
        val macarons = listOf(
            Macaron("Macaron Strawberry", "Rp 10.000", R.drawable.macaron_strawberry),
            Macaron("Macaron Vanilla", "Rp 12.000", R.drawable.macaron_vanilla),
            Macaron("Macaron Pistachio", "Rp 14.000", R.drawable.macaron_pistachio),
            Macaron("Macaron Blueberry", "Rp 13.000", R.drawable.macaron_blueberry),
            Macaron("Macaron Lemon", "Rp 11.000", R.drawable.macaron_lemon)
        )

        // Set adapter (pakai opsi 1: adapter tanpa context)
        rvMacarons.adapter = MacaronAdapter(macarons)
    }
}
