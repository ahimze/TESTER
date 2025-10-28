// MainActivity.kt (updated with validation)
package com.ahim.pertemuan3

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.Observer
import com.ahim.pertemuan3.databinding.ActivityMainBinding

class MainActivity: AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private lateinit var dao: PendudukDao
    private val exec = AppExecutor()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        dao = DatabasePenduduk.getDatabase(this).pendudukDao()

        val status = arrayOf("Belum Menikah", "Menikah", "Cerai")
        binding.spStatus.adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, status)

        binding.btnSimpan.setOnClickListener {
            val nama = binding.etNama.text.toString().trim()
            val nik = binding.etNik.text.toString().trim()
            val kab = binding.etKabupaten.text.toString().trim()
            val kec = binding.etKecamatan.text.toString().trim()
            val desa = binding.etDesa.text.toString().trim()
            val rt = binding.etRt.text.toString().trim()
            val rw = binding.etRw.text.toString().trim()
            val genderChecked = binding.rbLaki.isChecked || binding.rbPerempuan.isChecked

            if (nama.isEmpty() || nik.isEmpty() || kab.isEmpty() || kec.isEmpty() || desa.isEmpty() || rt.isEmpty() || rw.isEmpty() || !genderChecked) {
                Toast.makeText(this, "Semua data wajib diisi!", Toast.LENGTH_SHORT).show()
            }
            else {
                val gender = if (binding.rbLaki.isChecked) "Laki-Laki" else "Perempuan"
                val p = Penduduk(
                    nama = nama, nik = nik,
                    kabupaten = kab, kecamatan = kec,
                    desa = desa, rt = rt, rw = rw,
                    jenisKelamin = gender, statusPernikahan = binding.spStatus.selectedItem.toString()
                )
                Toast.makeText(this, "Data Berhasil Disimpan!", Toast.LENGTH_SHORT).show()
                exec.diskIO.execute { dao.insert(p) }
            }
        }

        binding.btnReset.setOnClickListener {
            exec.diskIO.execute { dao.deleteAll() }
            binding.etNama.text.clear(); binding.etNik.text.clear(); binding.etKabupaten.text.clear()
            binding.etKecamatan.text.clear(); binding.etDesa.text.clear(); binding.etRt.text.clear(); binding.etRw.text.clear()
            binding.rgGender.clearCheck(); binding.spStatus.setSelection(0)
            Toast.makeText(this, "Semua data berhasil dihapus!", Toast.LENGTH_SHORT).show()
        }
        dao.getAllPenduduk().observe(this, Observer { list ->
            if (list.isEmpty()) {
                binding.tvOutput.text = "Belum ada data warga yang tersimpan"
            } else {
                val display = list.mapIndexed { i, it ->
                    "${i + 1}. ${it.nama} (${it.jenisKelamin}) - ${it.statusPernikahan}\nNIK: ${it.nik}\nAlamat: RT ${it.rt}/RW ${it.rw}, ${it.desa}, ${it.kecamatan}, ${it.kabupaten}"
                }
                binding.tvOutput.text = display.joinToString("\n\n")
            }
        })

    }
}
