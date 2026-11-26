package cn.edu.sicnu.cs.lrj.weather

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.android.volley.Request
import com.android.volley.RequestQueue
import com.android.volley.toolbox.StringRequest
import com.android.volley.toolbox.Volley
import com.google.gson.Gson

class WeatherDetailActivity : AppCompatActivity() {
    private lateinit var tvInfo: TextView
    private lateinit var requestQueue: RequestQueue

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_weather_detail)
        tvInfo = findViewById(R.id.tv_weather_info)
        requestQueue = Volley.newRequestQueue(this)

        val city = intent.getSerializableExtra("city_data") as City
        val url = "http://t.weather.itboy.net/api/weather/city/${city.cityCode}"

        val stringRequest = StringRequest(
            Request.Method.GET, url,
            { response ->
                val weather: WeatherResponse = Gson().fromJson(response, WeatherResponse::class.java)
                val sb = StringBuilder()
                sb.append("城市：${weather.cityInfo.city}\n")
                sb.append("更新时间：${weather.cityInfo.updateTime}\n")
                sb.append("当前温度：${weather.data.wendu} ℃\n")
                sb.append("湿度：${weather.data.shidu}\n")
                sb.append("风向风力：${weather.data.fengxiang} ${weather.data.fengli}\n")
                sb.append("\n====今日预报====\n")
                val today = weather.data.forecast[0]
                sb.append("日期：${today.date}\n天气：${today.type}\n最高：${today.high}\n最低：${today.low}")

                tvInfo.text = sb.toString()
            },
            { error ->
                tvInfo.text = "网络请求失败！${error.message}"
            }
        )
        requestQueue.add(stringRequest)
    }

    override fun onDestroy() {
        super.onDestroy()
        requestQueue.cancelAll(this)
    }
}
