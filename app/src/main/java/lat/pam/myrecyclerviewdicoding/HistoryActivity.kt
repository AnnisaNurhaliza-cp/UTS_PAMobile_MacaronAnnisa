package lat.pam.myrecyclerviewdicoding

import android.content.Intent
import android.content.SharedPreferences
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class HistoryActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_history)

        val tvHistory = findViewById<TextView>(R.id.tvOrderHistory)
        val btnBack = findViewById<Button>(R.id.btnBackHome)

        val sharedPref: SharedPreferences = getSharedPreferences("OrderData", MODE_PRIVATE)
        val name = sharedPref.getString("name", null)
        val phone = sharedPref.getString("phone", null)
        val address = sharedPref.getString("address", null)
        val product = sharedPref.getString("product", null)
        val price = sharedPref.getString("price", null)

        if (name != null && product != null) {
            tvHistory.text = """
                Produk: $product
                Harga: $price

                Pemesan:
                Nama: $name
                Telepon: $phone
                Alamat: $address
            """.trimIndent()
        } else {
            tvHistory.text = "Belum ada pesanan tersimpan."
        }

        btnBack.setOnClickListener {
            startActivity(Intent(this, OrderActivity::class.java))
            finish()
        }
    }
}
