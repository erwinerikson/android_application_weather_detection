package my.id.apm.weatherdetection.ui.home

import android.content.Context
import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.android.volley.Response
import com.android.volley.VolleyError
import com.android.volley.toolbox.StringRequest
import com.android.volley.toolbox.Volley
import my.id.apm.weatherdetection.networks.Constants
import my.id.apm.weatherdetection.utils.Event
import org.json.JSONException
import org.json.JSONObject


class HomeViewModel : ViewModel() {

    private val _textTemperature = MutableLiveData<String>()
    val textTemperature: LiveData<String> = _textTemperature

    private val _textHumidity = MutableLiveData<String>()
    val textHumidity: LiveData<String> = _textHumidity

    private val _textUltraviolet = MutableLiveData<String>()
    val textUltraviolet: LiveData<String> = _textUltraviolet

    private val _textAtmosphere = MutableLiveData<String>()
    val textAtmosphere: LiveData<String> = _textAtmosphere

    private val _textRain = MutableLiveData<String>()
    val textRain: LiveData<String> = _textRain

    private val _textWater = MutableLiveData<String>()
    val textWater: LiveData<String> = _textWater

    private val _textWind = MutableLiveData<String>()
    val textWind: LiveData<String> = _textWind

    private val _textInfo = MutableLiveData<Int>()
    val textInfo: LiveData<Int> = _textInfo

    private val _textResp = MutableLiveData<Event<String>>()
    val textResp: LiveData<Event<String>> = _textResp

    fun readWeather(context: Context) {
        val stringRequest: StringRequest = object : StringRequest(
            Method.GET,
            Constants.URL_API_READ,
            Response.Listener { response: String? ->
                try {
                    val obj = response?.let { JSONObject(it) }

                    // Getting JSON Array node
                    val feeds = obj?.getJSONArray("feeds")
                    val c = feeds?.getJSONObject(0)
                    val temp = c?.getString("field1").toString()
                    _textTemperature.value = if (temp.length > 5) temp.substring(0, 5) else temp
                    val humidity = c?.getString("field2").toString()
                    _textHumidity.value = if (humidity.length > 5) humidity.substring(0, 5) else humidity
                    val ultraviolet = c?.getString("field3").toString()
                    _textUltraviolet.value = if (ultraviolet.length > 5) ultraviolet.substring(0, 5) else ultraviolet
                    val atmosphere = c?.getString("field4").toString()
                    _textAtmosphere.value = if (atmosphere.length > 7) atmosphere.substring(0, 7) else atmosphere
                    val rain = c?.getString("field5").toString()
                    _textRain.value = if (rain.length > 5) rain.substring(0, 5) else rain
                    val water = c?.getString("field6")
                    _textWater.value = water.toString()
                    val wind = c?.getString("field7")
                    _textWind.value = wind.toString()

                    val valueRain: Int = rain.toFloat().toInt()
                    val valueWind: Int = wind.toString().toFloat().toInt()

                    if (valueRain >= 100 || valueWind >= 17) {
                        _textInfo.value = 2
                    } else if (valueRain >= 20 || valueWind >= 5) {
                        _textInfo.value = 1
                    } else {
                        _textInfo.value = 0
                    }
                } catch (e: JSONException) {
                    e.printStackTrace()
                }
            },
            Response.ErrorListener { error: VolleyError? ->
                Log.e("Volley", error.toString())
            }

        ){}
        val requestQueue = Volley.newRequestQueue(context)
        requestQueue.add(stringRequest)
    }

    fun resetRain(
        temp: String,
        humidity: String,
        ultraviolet: String,
        atmosphere: String,
        rain: String,
        water: String,
        wind: String,
        context: Context
    ) {
        val stringRequest: StringRequest = object : StringRequest(
            Method.POST,
            Constants.URL_RESET,
            Response.Listener { response: String? ->
                try {
                    val obj = response?.let { JSONObject(it) }
                    val resp: String = obj.toString()
                    if (resp != "0") {
                        _textResp.value = Event("Data berhasil di reset!")
                    }
                } catch (e: JSONException) {
                    e.printStackTrace()
                }
            },
            Response.ErrorListener { error: VolleyError ->
                Log.e("Volley", error.toString())
            }
        ) {
            override fun getParams(): Map<String, String> {
                val params: MutableMap<String, String> = HashMap()
                params["api_key"] = Constants.API_KEY
                params["field1"] = temp
                params["field2"] = humidity
                params["field3"] = ultraviolet
                params["field4"] = atmosphere
                params["field5"] = rain
                params["field6"] = water
                params["field7"] = wind
                params["field8"] = "1"
                return params
            }
        }
        val requestQueue = Volley.newRequestQueue(context)
        requestQueue.add(stringRequest)
    }
}