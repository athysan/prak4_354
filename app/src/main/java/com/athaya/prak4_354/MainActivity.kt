package com.athaya.prak4_354

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.athaya.prak4_354.data.DatabaseKewarganegaraan
import com.athaya.prak4_354.data.Kewarganegaraan
import com.athaya.prak4_354.util.AppExecutor

class MainActivity : AppCompatActivity() {

    private lateinit var db: DatabaseKewarganegaraan
    private lateinit var outputText: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        db = DatabaseKewarganegaraan.getDatabase(this)

        val nama = findViewById<EditText>(R.id.NamaLengkap)
        val nik = findViewById<EditText>(R.id.NIK)
        val kabupaten = findViewById<EditText>(R.id.Kabupaten)
        val kecamatan = findViewById<EditText>(R.id.Kecamatan)
        val desa = findViewById<EditText>(R.id.Desa)
        val rt = findViewById<EditText>(R.id.RT)
        val rw = findViewById<EditText>(R.id.RW)
        val rg = findViewById<RadioGroup>(R.id.BtnGrp)
        val spStatus = findViewById<Spinner>(R.id.spStatus)
        val btnSimpan = findViewById<Button>(R.id.SimpanBtn)
        val btnReset = findViewById<Button>(R.id.ResetBtn)
        outputText = findViewById(R.id.outputText)

        btnSimpan.setOnClickListener {
            // Validasi semua input
            if (nama.text.isEmpty() || nik.text.isEmpty() || kabupaten.text.isEmpty() ||
                kecamatan.text.isEmpty() || desa.text.isEmpty() ||
                rt.text.isEmpty() || rw.text.isEmpty() || rg.checkedRadioButtonId == -1
            ) {
                Toast.makeText(this, "Semua data harus diisi!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            if (nik.text.length < 16) {
                Toast.makeText(this, "NIK harus terdiri dari minimal 16 karakter!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }


            val selectedGenderId = rg.checkedRadioButtonId
            val gender = findViewById<RadioButton>(selectedGenderId).text.toString()

            val data = Kewarganegaraan(
                namaLengkap = nama.text.toString(),
                nik = nik.text.toString(),
                kabupaten = kabupaten.text.toString(),
                kecamatan = kecamatan.text.toString(),
                desa = desa.text.toString(),
                rt = rt.text.toString(),
                rw = rw.text.toString(),
                jenisKelamin = gender,
                statusPernikahan = spStatus.selectedItem.toString()
            )

            AppExecutor.databaseExecutor.execute {
                db.kewarganegaraanDao().insertData(data)
                val allData = db.kewarganegaraanDao().getAllData()

                val sb = StringBuilder()
                var i = 1
                for (item in allData) {
                    sb.append("$i. ${item.namaLengkap} (${item.jenisKelamin}) - ${item.statusPernikahan}\n")
                    sb.append("NIK: ${item.nik}\n")
                    sb.append("Alamat: RT ${item.rt}/RW ${item.rw}, ${item.desa}, ${item.kecamatan}, ${item.kabupaten}\n\n")
                    i++
                }

                runOnUiThread {
                    Toast.makeText(this, "Data berhasil disimpan!", Toast.LENGTH_SHORT).show()
                    outputText.text = sb.toString()
                }
            }
        }

        btnReset.setOnClickListener {
            AppExecutor.databaseExecutor.execute {
                db.kewarganegaraanDao().deleteAll()
                runOnUiThread {
                    nama.text.clear()
                    nik.text.clear()
                    kabupaten.text.clear()
                    kecamatan.text.clear()
                    desa.text.clear()
                    rt.text.clear()
                    rw.text.clear()
                    rg.clearCheck()
                    spStatus.setSelection(0)
                    outputText.text = ""
                    Toast.makeText(this, "Semua data telah dihapus!", Toast.LENGTH_SHORT).show()
                }
            }
        }

        // Tampilkan data lama saat aplikasi dibuka
        tampilkanData()
    }

    private fun tampilkanData() {
        AppExecutor.databaseExecutor.execute {
            val allData = db.kewarganegaraanDao().getAllData()
            val sb = StringBuilder()
            var i = 1
            for (item in allData) {
                sb.append("$i. ${item.namaLengkap} (${item.jenisKelamin}) - ${item.statusPernikahan}\n")
                sb.append("NIK: ${item.nik}\n")
                sb.append("Alamat: RT ${item.rt}/RW ${item.rw}, ${item.desa}, ${item.kecamatan}, ${item.kabupaten}\n\n")
                i++
            }
            runOnUiThread {
                outputText.text = sb.toString()
            }
        }
    }
}
