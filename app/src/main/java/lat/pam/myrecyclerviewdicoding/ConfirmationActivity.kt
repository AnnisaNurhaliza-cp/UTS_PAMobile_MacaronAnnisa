package lat.pam.myrecyclerviewdicoding

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView

class ConfirmationActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_confirmation)

        val imgMacaron = findViewById<ImageView>(R.id.imgMacaronConfirm)
        val tvName = findViewById<TextView>(R.id.tvMacaronNameConfirm)
        val tvPrice = findViewById<TextView>(R.id.tvMacaronPriceConfirm)
        val btnConfirm = findViewById<Button>(R.id.btnConfirmOrder)
        val btnBack = findViewById<Button>(R.id.btnBackOrder)

        // Ambil data dari Intent
        val name = intent.getStringExtra("name")
        val price = intent.getStringExtra("price")
        val imageResId = intent.getIntExtra("imageResId", 0)

        // Tampilkan data
        tvName.text = name
        tvPrice.text = price
        imgMacaron.setImageResource(imageResId)

        // Tombol konfirmasi → tampilkan pesan atau arahkan ke halaman berikut
        btnConfirm.setOnClickListener {
            val intent = Intent(this, AddressActivity::class.java)
            startActivity(intent)
        }

        // Tombol kembali → balik ke daftar
        btnBack.setOnClickListener {
            finish()
        }
    }
}
