package lat.pam.myrecyclerviewdicoding

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class SuccessActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_success)

        val tvMessage = findViewById<TextView>(R.id.tvSuccessMessage)
        val tvUserData = findViewById<TextView>(R.id.tvUserData)
        val btnBack = findViewById<Button>(R.id.btnBackToHome)

        // Ambil data dari AddressActivity
        val name = intent.getStringExtra("name")
        val phone = intent.getStringExtra("phone")
        val address = intent.getStringExtra("address")

        tvUserData.text = """
            Nama: $name
            Telepon: $phone
            Alamat: $address
        """.trimIndent()

        btnBack.setOnClickListener {
            val intent = Intent(this, OrderActivity::class.java)
            startActivity(intent)
            finish()
        }
    }
}
