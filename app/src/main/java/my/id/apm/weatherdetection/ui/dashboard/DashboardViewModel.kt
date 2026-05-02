package my.id.apm.weatherdetection.ui.dashboard

import android.content.Context
import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.android.volley.Response
import com.android.volley.VolleyError
import com.android.volley.toolbox.StringRequest
import com.android.volley.toolbox.Volley
import com.github.mikephil.charting.data.Entry
import my.id.apm.weatherdetection.networks.Constants
import org.json.JSONException
import org.json.JSONObject

class DashboardViewModel : ViewModel() {

    private val _url1 = MutableLiveData<String>().apply {
        value = Constants.URL_WIDGETS + "903276"
    }
    val url1: LiveData<String> = _url1

    private val _url2 = MutableLiveData<String>().apply {
        value = Constants.URL_WIDGETS + "904007"
    }
    val url2: LiveData<String> = _url2

    private val _url3 = MutableLiveData<String>().apply {
        value = Constants.URL_WIDGETS + "904013"
    }
    val url3: LiveData<String> = _url3

    private val _tempData = MutableLiveData<ArrayList<Entry>>()
    val tempData: LiveData<ArrayList<Entry>> = _tempData

    private val _humidityData = MutableLiveData<ArrayList<Entry>>()
    val humidityData: LiveData<ArrayList<Entry>> = _humidityData

    private val _ultravioletData = MutableLiveData<ArrayList<Entry>>()
    val ultravioletData: LiveData<ArrayList<Entry>> = _ultravioletData

    private val _atmosphereData = MutableLiveData<ArrayList<Entry>>()
    val atmosphereData: LiveData<ArrayList<Entry>> = _atmosphereData

    private val _rainData = MutableLiveData<ArrayList<Entry>>()
    val rainData: LiveData<ArrayList<Entry>> = _rainData

    private val _waterData = MutableLiveData<ArrayList<Entry>>()
    val waterData: LiveData<ArrayList<Entry>> = _waterData

    private val _windData = MutableLiveData<ArrayList<Entry>>()
    val windData: LiveData<ArrayList<Entry>> = _windData

    fun readTemp(context: Context) {
        val temp = ArrayList<Entry>()
        val stringRequest: StringRequest = object : StringRequest(
            Method.GET,
            Constants.URL_FIELDS + "1.json?results=10",
            Response.Listener { response: String? ->
                try {
                    val obj = response?.let { JSONObject(it) }
                    val feeds = obj?.getJSONArray("feeds")
                    for (i in 0 until 10) {
                        temp.add(Entry(i.toFloat(), feeds?.getJSONObject(i)?.get("field1").toString().toFloat()))
                    }
                    _tempData.value = temp
                    readHumidity(context)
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

    fun readHumidity(context: Context) {
        val humidity = ArrayList<Entry>()
        val stringRequest: StringRequest = object : StringRequest(
            Method.GET,
            Constants.URL_FIELDS + "2.json?results=10",
            Response.Listener { response: String? ->
                try {
                    val obj = response?.let { JSONObject(it) }
                    val feeds = obj?.getJSONArray("feeds")
                    for (i in 0 until 10) {
                        humidity.add(Entry(i.toFloat(), feeds?.getJSONObject(i)?.get("field2").toString().toFloat()))
                    }
                    _humidityData.value = humidity
                    readUltraviolet(context)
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

    fun readUltraviolet(context: Context) {
        val ultraviolet = ArrayList<Entry>()
        val stringRequest: StringRequest = object : StringRequest(
            Method.GET,
            Constants.URL_FIELDS + "3.json?results=10",
            Response.Listener { response: String? ->
                try {
                    val obj = response?.let { JSONObject(it) }
                    val feeds = obj?.getJSONArray("feeds")
                    for (i in 0 until 10) {
                        ultraviolet.add(Entry(i.toFloat(), feeds?.getJSONObject(i)?.get("field3").toString().toFloat()))
                    }
                    _ultravioletData.value = ultraviolet
                    readAtmosphere(context)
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

    fun readAtmosphere(context: Context) {
        val atmosphere = ArrayList<Entry>()
        val stringRequest: StringRequest = object : StringRequest(
            Method.GET,
            Constants.URL_FIELDS + "4.json?results=10",
            Response.Listener { response: String? ->
                try {
                    val obj = response?.let { JSONObject(it) }
                    val feeds = obj?.getJSONArray("feeds")
                    for (i in 0 until 10) {
                        atmosphere.add(Entry(i.toFloat(), feeds?.getJSONObject(i)?.get("field4").toString().toFloat()))
                    }
                    _atmosphereData.value = atmosphere
                    readRain(context)
                    //readWater(context)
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

    fun readRain(context: Context) {
        val rain = ArrayList<Entry>()
        val stringRequest: StringRequest = object : StringRequest(
            Method.GET,
            Constants.URL_FIELDS + "5.json?results=10",
            Response.Listener { response: String? ->
                try {
                    val obj = response?.let { JSONObject(it) }
                    val feeds = obj?.getJSONArray("feeds")
                    for (i in 0 until 10) {
                        rain.add(Entry(i.toFloat(), feeds?.getJSONObject(i)?.get("field5").toString().toFloat()))
                    }
                    _rainData.value = rain
                    readWater(context)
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

    fun readWater(context: Context) {
        val water = ArrayList<Entry>()
        val stringRequest: StringRequest = object : StringRequest(
            Method.GET,
            Constants.URL_FIELDS + "6.json?results=10",
            Response.Listener { response: String? ->
                try {
                    val obj = response?.let { JSONObject(it) }
                    val feeds = obj?.getJSONArray("feeds")
                    for (i in 0 until 10) {
                        water.add(Entry(i.toFloat(), feeds?.getJSONObject(i)?.get("field6").toString().toFloat()))
                    }
                    _waterData.value = water
                    readWind(context)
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

    fun readWind(context: Context) {
        val wind = ArrayList<Entry>()
        val stringRequest: StringRequest = object : StringRequest(
            Method.GET,
            Constants.URL_FIELDS + "7.json?results=10",
            Response.Listener { response: String? ->
                try {
                    val obj = response?.let { JSONObject(it) }
                    val feeds = obj?.getJSONArray("feeds")
                    for (i in 0 until 10) {
                        wind.add(Entry(i.toFloat(), feeds?.getJSONObject(i)?.get("field7").toString().toFloat()))
                    }
                    _windData.value = wind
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
}