package com.example.zd7_v8.ui

import android.widget.ImageView
import com.example.zd7_v8.R
import com.squareup.picasso.Picasso

/**
 * Загрузка фотографий мебели через Picasso.
 * Если в настройках указано "res:имя", картинка берётся из res/drawable,
 * иначе изображение загружается по URL из интернета.
 */
object ImageLoader {

    @JvmStatic
    fun load(view: ImageView, source: String?) {
        val picasso = Picasso.get()
        if (source.isNullOrBlank()) {
            picasso.load(R.drawable.ic_furniture)
                .placeholder(R.drawable.ic_furniture)
                .error(R.drawable.ic_furniture)
                .into(view)
            return
        }
        if (source.startsWith("res:")) {
            val name = source.substring(4)
            val id = view.context.resources
                .getIdentifier(name, "drawable", view.context.packageName)
            picasso.load(if (id == 0) R.drawable.ic_furniture else id)
                .placeholder(R.drawable.ic_furniture)
                .error(R.drawable.ic_furniture)
                .into(view)
        } else {
            picasso.load(source)
                .placeholder(R.drawable.ic_furniture)
                .error(R.drawable.ic_furniture)
                .into(view)
        }
    }
}
