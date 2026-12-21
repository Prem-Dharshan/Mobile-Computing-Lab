package com.example.image_gallery_gridview

import android.R
import android.content.Context
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat


class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    class GridViewAdapter(private val context: Context, imageItems: ArrayList<ImageItem>) :
        BaseAdapter() {
        private val imageItems: ArrayList<ImageItem> = imageItems

        override fun getCount(): Int {
            return imageItems.size
        }

        override fun getItem(position: Int): Any {
            return imageItems[position]
        }

        override fun getItemId(position: Int): Long {
            return position.toLong()
        }

        override fun getView(position: Int, convertView: View, parent: ViewGroup): View {
            var convertView = convertView
            if (convertView == null) {
                convertView =
                    LayoutInflater.from(context).inflate(R.layout.grid_item_layout, parent, false)
            }

            val currentItem: ImageItem = imageItems[position]

            val imageView = convertView.findViewById<ImageView>(R.id.imageView)
            val textView = convertView.findViewById<TextView>(R.id.textView)

            imageView.setImageResource(currentItem.getImageId())
            textView.setText(currentItem.getDescription())

            return convertView
        }
    }

}