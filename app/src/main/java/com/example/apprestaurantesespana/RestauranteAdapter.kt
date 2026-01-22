package com.example.apprestaurantesespana

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.apprestaurantesespana.databinding.ItemRestauranteBinding

class RestauranteAdapter(
    private val lista: List<Restaurante>,
    private val onClick: (Restaurante) -> Unit
) : RecyclerView.Adapter<RestauranteAdapter.ViewHolder>() {

    class ViewHolder(val binding: ItemRestauranteBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemRestauranteBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val res = lista[position]
        holder.binding.tvNombre.text = res.nombre
        holder.binding.tvTipo.text = res.tipo
        holder.binding.tvDireccion.text = res.direccion
        holder.binding.tvRating.text = res.calificacion.toString()

        holder.root.setOnClickListener { onClick(res) }
    }

    override fun getItemCount() = lista.size
}