package cn.edu.sicnu.cs.lrj.weather

import android.content.Intent
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.ListView
import androidx.appcompat.app.AppCompatActivity
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.io.BufferedReader
import java.io.InputStreamReader

class MainActivity : AppCompatActivity() {
    private lateinit var listView: ListView
    private var cityList: MutableList<City> = mutableListOf()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        listView = findViewById(R.id.lv_city)

        CoroutineScope(Dispatchers.IO).launch {
            val jsonStr = readRawFile(R.raw.city_list)
            val type = object : TypeToken<List<City>>() {}.type
            cityList = Gson().fromJson(jsonStr, type)

            withContext(Dispatchers.Main) {
                val nameList = cityList.map { it.cityName }
                val adapter = ArrayAdapter(this@MainActivity,
                    android.R.layout.simple_list_item_1, nameList)
                listView.adapter = adapter
            }
        }

        listView.setOnItemClickListener { _, _, position, _ ->
            val selectCity = cityList[position]
            val intent = Intent(this, WeatherDetailActivity::class.java)
            intent.putExtra("city_data", selectCity)
            startActivity(intent)
        }
    }

    private fun readRawFile(rawId: Int): String {
        val inputReader = InputStreamReader(resources.openRawResource(rawId))
        val bufReader = BufferedReader(inputReader)
        var line: String?
        val sb = StringBuilder()
        while (bufReader.readLine().also { line = it } != null) {
            sb.append(line)
        }
        bufReader.close()
        inputReader.close()
        return sb.toString()
    }
}
