package com.jacky.posttest4_398

import android.os.Bundle
import android.view.View
import android.widget.ArrayAdapter
import android.widget.AutoCompleteTextView
import android.widget.RadioButton
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.LiveData
import androidx.lifecycle.Observer
import androidx.recyclerview.widget.LinearLayoutManager
import com.jacky.posttest4_398.databinding.ActivityMainBinding
import kotlin.text.insert

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var db: AppDatabase
    private lateinit var wargaDao: WargaNegaraDao
    private lateinit var appExecutors: AppExecutor
    private lateinit var wargaAdapter: WargaAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        appExecutors = AppExecutor()
        db = AppDatabase.getDatabase(applicationContext)
        wargaDao = db.wargaNegaraDao()

        setupSpinner()
        setupRecyclerView()
        observeData()

        binding.btnSimpanData.setOnClickListener {
            simpanData()
        }

        binding.btnResetData.setOnClickListener {
            resetData()
        }
    }

    private fun setupSpinner() {
        val statusPernikahanArray = resources.getStringArray(R.array.status_pernikahan_array)
        val adapter = ArrayAdapter(this, android.R.layout.simple_dropdown_item_1line, statusPernikahanArray)
        (binding.spStatusPernikahan as? AutoCompleteTextView)?.setAdapter(adapter)
    }

    private fun observeData() {
        val wargaList: LiveData<List<WargaNegara>> = wargaDao.getAllWarga()
        wargaList.observe(this, Observer { list ->

            if (list.isEmpty()) {
                binding.rvWarga.visibility = View.GONE
                binding.tvDaftarWarga.visibility = View.VISIBLE
            } else {
                wargaAdapter.setData(list)
                binding.rvWarga.visibility = View.VISIBLE
                binding.tvDaftarWarga.visibility = View.GONE
            }
        })
    }

    private fun simpanData() {
        val nama = binding.etNamaLengkap.text.toString().trim()
        val nik = binding.etNIK.text.toString().trim()
        val kabupaten = binding.etKabupaten.text.toString().trim()
        val kecamatan = binding.etKecamatan.text.toString().trim()
        val desa = binding.etDesa.text.toString().trim()
        val rt = binding.etRT.text.toString().trim()
        val rw = binding.etRW.text.toString().trim()
        val selectedJkId = binding.rgJenisKelamin.checkedRadioButtonId
        val statusPernikahan = binding.spStatusPernikahan.text.toString()

        if (nama.isEmpty() || nik.isEmpty() || kabupaten.isEmpty() || kecamatan.isEmpty() ||
            desa.isEmpty() || rt.isEmpty() || rw.isEmpty() || selectedJkId == -1) {
            Toast.makeText(this, "Semua data harus diisi King!", Toast.LENGTH_SHORT).show()
            return
        }

        if (!isNumeric(nik) || !isNumeric(rt) || !isNumeric(rw)) {
            Toast.makeText(this, "NIK, RT, dan RW harus diisi dengan angka Sir..", Toast.LENGTH_SHORT).show()
            return
        }

        val jenisKelamin = findViewById<RadioButton>(selectedJkId).text.toString()

        val newWarga = WargaNegara(
            namaLengkap = nama,
            nik = nik,
            kabupaten = kabupaten,
            kecamatan = kecamatan,
            desa = desa,
            rt = rt,
            rw = rw,
            jenisKelamin = jenisKelamin,
            statusPernikahan = statusPernikahan
        )

        appExecutors.diskIO.execute {
            wargaDao.insert(newWarga)

            runOnUiThread {
                Toast.makeText(this, "Data Bansos berhasil disimpan!", Toast.LENGTH_SHORT).show()
                resetFields()
            }
        }
    }

    private fun isNumeric(s: String): Boolean {
        return s.matches(Regex("\\d+"))
    }

    private fun resetData() {
        appExecutors.diskIO.execute {
            wargaDao.deleteAll()
            runOnUiThread {
                resetFields()
                Toast.makeText(this, "Semua data Bansos berhasil dihapus!", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun resetFields() {
        binding.etNamaLengkap.text?.clear()
        binding.etNIK.text?.clear()
        binding.etKabupaten.text?.clear()
        binding.etKecamatan.text?.clear()
        binding.etDesa.text?.clear()
        binding.etRT.text?.clear()
        binding.etRW.text?.clear()
        binding.rgJenisKelamin.clearCheck()
        binding.spStatusPernikahan.text.clear()
    }

    private fun setupRecyclerView() {
        wargaAdapter = WargaAdapter()
        binding.rvWarga.apply {
            adapter = wargaAdapter
            layoutManager = LinearLayoutManager(this@MainActivity)
        }
    }
}