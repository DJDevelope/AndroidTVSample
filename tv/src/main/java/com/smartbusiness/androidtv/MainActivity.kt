package com.smartbusiness.androidtv

import android.content.Context
import android.os.Bundle
import android.service.persistentdata.PersistentDataBlockManager
import android.util.Log
import android.widget.ImageView
import android.widget.TextView
import androidx.fragment.app.FragmentActivity
import com.bumptech.glide.Glide
import com.google.gson.Gson
import java.io.BufferedReader
import java.io.InputStream
import java.io.InputStreamReader

class MainActivity : FragmentActivity() {

    lateinit var txtTitle: TextView
    lateinit var txtSubtitle: TextView
    lateinit var txtDescription: TextView

    lateinit var imgBanner: ImageView
    lateinit var listFragment: ListFragment


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)


        imgBanner = findViewById<ImageView>(R.id.img_banner)
        txtTitle = findViewById<TextView>(R.id.title)
        txtSubtitle = findViewById<TextView>(R.id.sub_title)
        txtDescription= findViewById<TextView>(R.id.description)

        listFragment = ListFragment()
        val transaction = supportFragmentManager.beginTransaction()
        transaction.add(R.id.list_fragment, listFragment)
        transaction.commit()

        checkPersistentDataBlockSafe()

        listFragment.setOnContentSelectedListner { it ->
            println("ClickCalled: "+it.title)
            updateBanner(it)
        }

        val gson = Gson()
        try {
            val i: InputStream = this.assets.open("movies.json") // Check your file extension!
            val br = BufferedReader(InputStreamReader(i))
            val dataList: DataModel = gson.fromJson(br, DataModel::class.java)

            listFragment.bindData(dataList)

        } catch (e: Exception) {
            println("ClickCalled: "+e.message)
            e.printStackTrace()
        }


    }

    fun updateBanner(dataList: DataModel.Result.Detail) {
        txtTitle.text = dataList.title
        txtDescription.text = dataList.overview

        val url = "https://image.tmdb.org/t/p/w780" + dataList.backdrop_path
        Glide.with(this).load(url).into(imgBanner)
    }

    private fun checkPersistentDataBlockSafe() {
        try {
            val manager = getSystemService(PERSISTENT_DATA_BLOCK_SERVICE) as? PersistentDataBlockManager
            if (manager != null) {
                // Do your work here, e.g., check flash lock state
                // val flashLockState = manager.flashLockState
            } else {
                Log.w("MyApp", "PersistentDataBlockManager is null")
            }
        } catch (e: Exception) {
            // This catches the "ServiceNotFoundException" preventing a crash
            Log.e("MyApp", "Service not supported on this device", e)
        }
    }
}