package cn.edu.sicnu.cs.lrj.weather

data class WeatherResponse(
    val cityInfo: CityInfo,
    val data: WeatherData,
    val status: Int
)
data class CityInfo(
    val city: String,
    val citykey: String,
    val parent: String,
    val updateTime: String
)
data class WeatherData(
    val forecast: List<Forecast>,
    val shidu: String,
    val wendu: String,
    val fengxiang: String,
    val fengli: String
)
data class Forecast(
    val date: String,
    val high: String,
    val low: String,
    val type: String
)
