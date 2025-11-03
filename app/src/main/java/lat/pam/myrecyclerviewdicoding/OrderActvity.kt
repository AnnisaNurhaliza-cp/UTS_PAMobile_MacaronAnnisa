package lat.pam.myrecyclerviewdicoding

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import lat.pam.myrecyclerviewdicoding.adapter.MacaronAdapter
import lat.pam.myrecyclerviewdicoding.model.Macaron

class OrderActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_order)

        val recyclerView = findViewById<RecyclerView>(R.id.recyclerViewMacaron)
        recyclerView.layoutManager = LinearLayoutManager(this)

        val macaronList = listOf(
            Macaron("Macaron Blueberry", "Rp 12.000", R.drawable.macaron_blueberry),
            Macaron("Macaron Lemon", "Rp 12.000", R.drawable.macaron_lemon),
            Macaron("Macaron Pistachio", "Rp 13.000", R.drawable.macaron_pistachio),
            Macaron("Macaron Strawberry", "Rp 11.000", R.drawable.macaron_strawberry),
            Macaron("Macaron Vanilla", "Rp 12.000", R.drawable.macaron_vanilla)
        )

        // Buat adapter tanpa callback
        val adapter = MacaronAdapter(macaronList) { selectedMacaron ->
            val intent = Intent(this, AddressActivity::class.java)
            intent.putExtra("productName", selectedMacaron.name)
            intent.putExtra("productPrice", selectedMacaron.price)
            intent.putExtra("productImage", selectedMacaron.imageResId)
            startActivity(intent)
        }



        val btnHistory = findViewById<Button>(R.id.btnHistory)
        btnHistory.setOnClickListener {
            val intent = Intent(this, HistoryActivity::class.java)
            startActivity(intent)
        }
    }
}
