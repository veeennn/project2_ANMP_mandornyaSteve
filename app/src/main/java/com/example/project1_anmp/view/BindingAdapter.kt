package com.example.project1_anmp.view


import android.text.Editable
import android.text.TextWatcher
import android.widget.ImageView
import android.widget.TextView
import androidx.databinding.BindingAdapter
import androidx.databinding.InverseBindingAdapter
import androidx.databinding.InverseBindingListener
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
@BindingAdapter("android:textInt")
fun toString(view: TextView, value: Int) {
    view.text = value.toString()
}
@InverseBindingAdapter(attribute = "android:textInt")
fun getInt(view: TextView): Int {
    return view.text.toString().toIntOrNull() ?: 0
}
@BindingAdapter("android:textIntAttrChanged")
fun setIntListener(view: TextView, listener: InverseBindingListener?) {
    view.addTextChangedListener(object : TextWatcher {
        override fun afterTextChanged(s: Editable?) {
            listener?.onChange()
        }
        override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
        override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
    })
}

