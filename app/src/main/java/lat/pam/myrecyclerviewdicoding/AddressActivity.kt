package lat.pam.myrecyclerviewdicoding

import android.content.Intent
import android.content.SharedPreferences
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class AddressActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_address)

        val etName = findViewById<EditText>(R.id.etName)
        val etPhone = findViewById<EditText>(R.id.etPhone)
        val etAddress = findViewById<EditText>(R.id.etAddress)
        val btnSubmit = findViewById<Button>(R.id.btnSubmitAddress)

        btnSubmit.setOnClickListener {
            val name = etName.text.toString().trim()
            val phone = etPhone.text.toString().trim()
            val address = etAddress.text.toString().trim()

            if (name.isEmpty() || phone.isEmpty() || address.isEmpty()) {
                Toast.makeText(this, "Lengkapi semua data terlebih dahulu", Toast.LENGTH_SHORT).show()
            } else {
                // Simpan ke SharedPreferences
                val sharedPref: SharedPreferences = getSharedPreferences("OrderData", MODE_PRIVATE)
                val editor = sharedPref.edit()
                editor.putString("name", name)
                editor.putString("phone", phone)
                editor.putString("address", address)
                editor.putString("product", intent.getStringExtra("productName"))
                editor.putString("price", intent.getStringExtra("productPrice"))
                editor.apply()

                // Setelah disimpan, lanjut ke halaman sukses
                val intent = Intent(this, SuccessActivity::class.java)
                intent.putExtra("name", name)
                intent.putExtra("phone", phone)
                intent.putExtra("address", address)
                startActivity(intent)
                finish()
            }
        }
    }
}
