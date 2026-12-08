package ru.alyona.palette

import android.graphics.Rect
import android.view.View
import androidx.recyclerview.widget.RecyclerView

class ShadeSpacing(private val gapPx: Int) : RecyclerView.ItemDecoration() {
    override fun getItemOffsets(
        outRect: Rect, view: View, parent: RecyclerView, state: RecyclerView.State
    ) {
        outRect.set(0, 0, 0, gapPx)
    }
}
