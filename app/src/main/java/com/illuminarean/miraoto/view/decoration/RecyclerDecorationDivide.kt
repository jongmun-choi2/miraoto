package com.illuminarean.miraoto.view.decoration

import android.graphics.Rect
import android.view.View
import androidx.recyclerview.widget.RecyclerView

class RecyclerDecorationDivide(val value : Int, val isHorizontal : Boolean = false) : RecyclerView.ItemDecoration() {

    override fun getItemOffsets(
        outRect: Rect,
        view: View,
        parent: RecyclerView,
        state: RecyclerView.State
    ) {
        super.getItemOffsets(outRect, view, parent, state)

        if(parent.adapter != null && parent.getChildAdapterPosition(view) != parent.adapter!!.itemCount -1) if(isHorizontal) outRect.right = value else outRect.bottom = value
    }
}