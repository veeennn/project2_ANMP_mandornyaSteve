package com.example.project1_anmp.view

import android.widget.ImageView
import androidx.databinding.BindingAdapter
import com.example.project1_anmp.R
@BindingAdapter("android:imageUrl")
fun loadImage(view: ImageView, url:String){

    if (url == "Water") {
        view.setImageResource(R.drawable.baseline_water_drop_24)
    } else if (url == "Exercise") {
        view.setImageResource(R.drawable.baseline_handshake_24)
    } else if (url == "Book") {
        view.setImageResource(R.drawable.baseline_book_24)
    } else if (url == "Meditation") {
        view.setImageResource(R.drawable.baseline_nature_people_24)
    } else {
        view.setImageResource(R.drawable.ic_launcher_foreground)
    }
}
