package com.abdallamusa.worldlandmarksapp

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.Spinner
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import org.intellij.lang.annotations.JdkConstants
import androidx.core.net.toUri

class MainActivity : AppCompatActivity(), AdapterView.OnItemSelectedListener {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }



        val spinner: Spinner = findViewById(R.id.landmarks_spinner)

// for collapsed state
        val spinnerAdapter = ArrayAdapter.createFromResource(
            this,
            R.array.landmarks_array,
            android.R.layout.simple_spinner_item
        )
// for drop down state
        spinnerAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)

        spinner.adapter =spinnerAdapter

spinner.onItemSelectedListener = this



    }



    override fun onItemSelected(
        spinner: AdapterView<*>?,
        p1: View?,
        position: Int,
        id: Long
    ) {

        if (position == 0) return // to not call google search for the first item
        val selectedItem = spinner?.getItemAtPosition(position)

        val textToBeSearched = selectedItem?.toString()

        textToBeSearched?.let { // make sure to use non-null text to be searched
            val googleUrlWithText = "https://www.google.com/search?q=$it"
            val intent = Intent(Intent.ACTION_VIEW, googleUrlWithText.toUri())
            startActivity(intent)
        }



    }

    override fun onNothingSelected(p0: AdapterView<*>?) {

    }


}