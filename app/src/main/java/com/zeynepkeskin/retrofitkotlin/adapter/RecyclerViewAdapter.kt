package com.zeynepkeskin.retrofitkotlin.adapter

import android.graphics.Color
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.zeynepkeskin.retrofitkotlin.R
import com.zeynepkeskin.retrofitkotlin.model.CryptoModel

class RecyclerViewAdapter(private val cryptoList: ArrayList<CryptoModel>, private val listener :Listener) : RecyclerView.Adapter<RecyclerViewAdapter.RowHolder>() {

    interface Listener{
        fun onItemClick(cryptoModel: CryptoModel)
    }


    private val colors:Array<String> = arrayOf("#A0785A","#D68D27","#E2AF67","#87693D","#AB9677","#776953","#ADA597","#9F8763","#D8CFC0")



    class RowHolder (view: View): RecyclerView.ViewHolder(view) {
        fun bind(cryptoModel: CryptoModel,colors:Array<String>,position: Int,listener:Listener)
        {
            itemView.setOnClickListener {
                listener.onItemClick(cryptoModel)
            }
            itemView.setBackgroundColor(Color.parseColor(colors[position % 8]))
            val textViewName = itemView.findViewById<TextView>(R.id.text_name)
            textViewName.text = cryptoModel.currency
            val priceViewName = itemView.findViewById<TextView>(R.id.text_price)
            priceViewName.text = cryptoModel.price

        }


    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RowHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.row_layout,parent,false)
        return RowHolder(view)


    }

    override fun getItemCount(): Int {
        return  cryptoList.size

    }

    override fun onBindViewHolder(holder: RowHolder, position: Int) {
        holder.bind(cryptoList[position],colors,position,listener)



    }
}