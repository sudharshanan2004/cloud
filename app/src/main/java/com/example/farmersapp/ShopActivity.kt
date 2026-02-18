package com.example.farmersapp

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.ListView
import androidx.appcompat.app.AppCompatActivity

class ShopActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_shop)

        val listView: ListView = findViewById(R.id.listViewShops)


        val shops = listOf(
            "Shop 1 - Seeds",
            "Shop 2 - Fertilizers",
            "Shop 3 - Pesticides",
            "Shop 4 - Equipment",
            "Shop 5 - Organic Products"
        )

        val adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, shops)
        listView.adapter = adapter
    }
}
