package com.smartbusiness.androidtv

import android.os.Bundle
import android.view.View
import androidx.leanback.app.RowsSupportFragment
import androidx.leanback.widget.ArrayObjectAdapter
import androidx.leanback.widget.FocusHighlight
import androidx.leanback.widget.HeaderItem
import androidx.leanback.widget.ListRow
import androidx.leanback.widget.ListRowPresenter
import androidx.leanback.widget.OnItemViewClickedListener
import androidx.leanback.widget.OnItemViewSelectedListener
import androidx.leanback.widget.Presenter
import androidx.leanback.widget.Row
import androidx.leanback.widget.RowPresenter

/**
 * A fragment representing a list of Items.
 */
class ListFragment : RowsSupportFragment() {

    private var itemSeletedListner : ((DataModel.Result.Detail)-> Unit)? = null
//    private var rootAdapter: ArrayObjectAdapter = ArrayObjectAdapter(ListRowPresenter(FocusHighlight.ZOOM_FACTOR_MEDIUM))
    // Change this line:
    // private var rootAdapter: ArrayObjectAdapter = ArrayObjectAdapter(ListRowPresenter(FocusHighlight.ZOOM_FACTOR_MEDIUM))

    // To this:

    private val listRowPresenter = object : ListRowPresenter(FocusHighlight.ZOOM_FACTOR_MEDIUM) {
        override fun isUsingDefaultListSelectEffect(): Boolean {
            return false
        }
    }.apply {
        shadowEnabled = false
    }

    private var rootAdapter: ArrayObjectAdapter = ArrayObjectAdapter(listRowPresenter)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        adapter = rootAdapter

        onItemViewSelectedListener = ItemViewSelectedListner()
    }

    override fun onActivityCreated(savedInstanceState: android.os.Bundle?) {
        super.onActivityCreated(savedInstanceState)

        onItemViewClickedListener =
            OnItemViewClickedListener { itemViewHolder, item, rowViewHolder, row ->
                // Check if the clicked item is the data type we expect
                if (item is DataModel.Result.Detail) {
                    // TRIGGER the listener defined in MainActivity
                    itemSeletedListner?.invoke(item)
                }
            }
    }


    fun bindData(dataList: DataModel) {
        rootAdapter.clear()


        dataList.result.forEachIndexed { index, result ->

            val arrayObjectAdapter = ArrayObjectAdapter(ItemPresenter())
            result.details.forEach {
                arrayObjectAdapter.add(it)
            }

            val headerItem = HeaderItem(result.title)
            val listRow = ListRow(headerItem,arrayObjectAdapter )
            rootAdapter.add(listRow)
        }
    }


    fun setOnContentSelectedListner(listener: (DataModel.Result.Detail) -> Unit) {
        this.itemSeletedListner = listener
    }

    inner class ItemViewSelectedListner: OnItemViewSelectedListener{
        override fun onItemSelected(
            itemViewHolder: Presenter.ViewHolder?,
            item: Any?,
            rowViewHolder: RowPresenter.ViewHolder?,
            row: Row?
        ) {
            if(item is DataModel.Result.Detail){
                itemSeletedListner?.invoke(item)
            }
        }

    }



}