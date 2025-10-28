package com.jacky.posttest4_398

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class WargaAdapter : RecyclerView.Adapter<WargaAdapter.WargaViewHolder>() {

    private var wargaList = emptyList<WargaNegara>()

    inner class WargaViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvNamaJkStatus: TextView = itemView.findViewById(R.id.tvNamaJkStatus)
        val tvNik: TextView = itemView.findViewById(R.id.tvNik)
        val tvAlamat: TextView = itemView.findViewById(R.id.tvAlamat)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): WargaViewHolder {
        val itemView = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_warga, parent, false)
        return WargaViewHolder(itemView)
    }

    override fun onBindViewHolder(holder: WargaViewHolder, position: Int) {
        val currentItem = wargaList[position]

        val namaJkStatus = "${currentItem.namaLengkap} (${currentItem.jenisKelamin}) - ${currentItem.statusPernikahan}"
        val nik = "NIK: ${currentItem.nik}"
        val alamat = "Alamat: RT ${currentItem.rt}/RW ${currentItem.rw}, ${currentItem.desa}, ${currentItem.kecamatan}, ${currentItem.kabupaten}"

        holder.tvNamaJkStatus.text = namaJkStatus
        holder.tvNik.text = nik
        holder.tvAlamat.text = alamat
    }

    override fun getItemCount() = wargaList.size

    fun setData(warga: List<WargaNegara>) {
        this.wargaList = warga
        notifyDataSetChanged()
    }
}