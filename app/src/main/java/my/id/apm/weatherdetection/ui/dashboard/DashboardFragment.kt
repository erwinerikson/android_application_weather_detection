package my.id.apm.weatherdetection.ui.dashboard

import android.annotation.SuppressLint
import android.graphics.Color
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import com.github.mikephil.charting.charts.LineChart
import com.github.mikephil.charting.components.Legend
import com.github.mikephil.charting.components.XAxis
import com.github.mikephil.charting.data.Entry
import com.github.mikephil.charting.data.LineData
import com.github.mikephil.charting.data.LineDataSet
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.async
import kotlinx.coroutines.delay
import kotlinx.coroutines.isActive
import my.id.apm.weatherdetection.databinding.FragmentDashboardBinding

class DashboardFragment : Fragment() {

    private var _binding: FragmentDashboardBinding? = null
    private val binding get() = _binding!!

    @SuppressLint("SetJavaScriptEnabled")
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        val dashboardViewModel =
            ViewModelProvider(this)[DashboardViewModel::class.java]

        _binding = FragmentDashboardBinding.inflate(inflater, container, false)
        val root: View = binding.root

        val webView1: WebView = binding.webView1
        dashboardViewModel.url1.observe(viewLifecycleOwner) {
            settingWeb(webView1)
            webView1.loadUrl(it)
        }

        val webView2: WebView = binding.webView2
        dashboardViewModel.url2.observe(viewLifecycleOwner) {
            settingWeb(webView2)
            webView2.loadUrl(it)
        }

        val webView3: WebView = binding.webView3
        dashboardViewModel.url3.observe(viewLifecycleOwner) {
            settingWeb(webView3)
            webView3.loadUrl(it)
        }

        dashboardViewModel.tempData.observe(viewLifecycleOwner) {
            createChartTemp(it)
        }

        dashboardViewModel.humidityData.observe(viewLifecycleOwner) {
            createChartHumidity(it)
        }

        dashboardViewModel.ultravioletData.observe(viewLifecycleOwner) {
            createChartUltraviolet(it)
        }

        dashboardViewModel.atmosphereData.observe(viewLifecycleOwner) {
            createChartAtmosphere(it)
        }

        dashboardViewModel.rainData.observe(viewLifecycleOwner) {
            createChartRain(it)
        }

        dashboardViewModel.waterData.observe(viewLifecycleOwner) {
            createChartWater(it)
        }

        dashboardViewModel.windData.observe(viewLifecycleOwner) {
            createChartWind(it)
        }

        val job = CoroutineScope(Dispatchers.IO).launchPeriodicAsync(15000) {
            dashboardViewModel.readTemp(requireContext())
        }
        job.isActive

        return root
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    private fun createChartTemp(data: ArrayList<Entry>) {
        val lineChart: LineChart = binding.lineChartTemp
        val dataLineDataSet = LineDataSet(data, "Temperature (Suhu)")
        dataLineDataSet.color = Color.BLUE
        dataLineDataSet.setCircleColor(Color.BLUE)
        createLegend(lineChart, dataLineDataSet)
    }

    private fun createChartHumidity(data: ArrayList<Entry>) {
        val lineChart: LineChart = binding.lineChartHumidity
        val dataLineDataSet = LineDataSet(data, "Humidity (Kelembapan)")
        dataLineDataSet.color = Color.RED
        dataLineDataSet.setCircleColor(Color.RED)
        createLegend(lineChart, dataLineDataSet)
    }

    private fun createChartUltraviolet(data: ArrayList<Entry>) {
        val lineChart: LineChart = binding.lineChartUltraviolet
        val dataLineDataSet = LineDataSet(data, "Ultraviolet Intensity (Intensitas Ultraviolet)")
        dataLineDataSet.color = Color.GREEN
        dataLineDataSet.setCircleColor(Color.GREEN)
        createLegend(lineChart, dataLineDataSet)
    }

    private fun createChartAtmosphere(data: ArrayList<Entry>) {
        val lineChart: LineChart = binding.lineChartAtmosphere
        val dataLineDataSet = LineDataSet(data, "Atmosphere Pressure (Tekanan Atmosfer)")
        dataLineDataSet.color = Color.GRAY
        dataLineDataSet.setCircleColor(Color.GRAY)
        createLegend(lineChart, dataLineDataSet)
    }

    private fun createChartRain(data: ArrayList<Entry>) {
        val lineChart: LineChart = binding.lineChartRain
        val dataLineDataSet = LineDataSet(data, "Rain Intensity (Intensitas Hujan)")
        dataLineDataSet.color = Color.RED
        dataLineDataSet.setCircleColor(Color.RED)
        createLegend(lineChart, dataLineDataSet)
    }

    private fun createChartWater(data: ArrayList<Entry>) {
        val lineChart: LineChart = binding.lineChartWater
        val dataLineDataSet = LineDataSet(data, "Water Level (Level Air)")
        dataLineDataSet.color = Color.BLUE
        dataLineDataSet.setCircleColor(Color.BLUE)
        createLegend(lineChart, dataLineDataSet)
    }

    private fun createChartWind(data: ArrayList<Entry>) {
        val lineChart: LineChart = binding.lineChartWind
        val dataLineDataSet = LineDataSet(data, "Wind Speed (Kecepatan Angin)")
        dataLineDataSet.color = Color.GREEN
        dataLineDataSet.setCircleColor(Color.GREEN)
        createLegend(lineChart, dataLineDataSet)
    }

    private fun createLegend(lineChart: LineChart, lineDataSet: LineDataSet) {
        lineDataSet.mode = LineDataSet.Mode.CUBIC_BEZIER
        lineDataSet.circleRadius = 5f

        val legend = lineChart.legend
        legend.isEnabled = true
        legend.verticalAlignment = Legend.LegendVerticalAlignment.TOP
        legend.horizontalAlignment = Legend.LegendHorizontalAlignment.CENTER
        legend.orientation = Legend.LegendOrientation.HORIZONTAL
        legend.setDrawInside(false)

        lineChart.description.isEnabled = false
        lineChart.xAxis.position = XAxis.XAxisPosition.BOTTOM
        lineChart.data = LineData(lineDataSet)
        lineChart.animateXY(100, 500)
    }

    @SuppressLint("SetJavaScriptEnabled")
    fun settingWeb(webView: WebView) {
        webView.webViewClient = WebViewClient()
        webView.settings.mediaPlaybackRequiresUserGesture = false
        webView.settings.javaScriptEnabled = true
        webView.settings.loadWithOverviewMode = true
        webView.settings.setSupportZoom(true)
        webView.setInitialScale(150)
    }

    @Suppress("SameParameterValue")
    private fun CoroutineScope.launchPeriodicAsync(
        repeatMillis: Long,
        action: () -> Unit
    ) = this.async {
        if (repeatMillis > 0) {
            while (isActive) {
                action()
                delay(repeatMillis)
            }
        } else {
            action()
        }
    }
}