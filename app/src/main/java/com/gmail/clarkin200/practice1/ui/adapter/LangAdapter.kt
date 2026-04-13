package com.gmail.clarkin200.practice1.ui.adapter

import com.gmail.clarkin200.practice1.R
import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.ImageView
import android.widget.TextView
import com.gmail.clarkin200.practice1.model.LangItem


class LangAdapter(
    context: Context,
    private val items: List<LangItem>
) : ArrayAdapter<LangItem>(context, 0, items) {

    private fun makeView(position: Int, parent: ViewGroup): View {
        val v = LayoutInflater.from(context).inflate(R.layout.item_language, parent, false)
        val item = items[position]

        // Флаг и герб берём из текущих ресурсов.
        // Если у тебя разные картинки по locale-папкам, Android сам подставит нужные.
        v.findViewById<ImageView>(R.id.ivFlag).setImageResource(R.drawable.flag)
        v.findViewById<ImageView>(R.id.ivCoat).setImageResource(R.drawable.coat)

        return v
    }

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View =
        convertView ?: makeView(position, parent)

    override fun getDropDownView(position: Int, convertView: View?, parent: ViewGroup): View =
        convertView ?: makeView(position, parent)
}