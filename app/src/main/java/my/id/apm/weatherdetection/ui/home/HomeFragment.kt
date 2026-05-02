package my.id.apm.weatherdetection.ui.home

import android.annotation.SuppressLint
import android.os.Build
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextClock
import android.widget.TextView
import android.widget.Toast
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.async
import kotlinx.coroutines.delay
import kotlinx.coroutines.isActive
import my.id.apm.weatherdetection.R
import my.id.apm.weatherdetection.databinding.FragmentHomeBinding
import java.text.SimpleDateFormat
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter
import java.util.Date

class HomeFragment : Fragment() {

    private var valueTemp: String = "0.0"
    private var valueHumidity: String = "0.0"
    private var valueUltraviolet: String = "0.0"
    private var valueAtmosphere: String = "0.0"
    private var valueRain: String = "0.0"
    private var valueWater: String = "0"
    private var valueWind: String = "0"
    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!

        @SuppressLint("SuspiciousIndentation", "SetTextI18n")
        override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        val homeViewModel = ViewModelProvider(this)[HomeViewModel::class.java]

        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        val root: View = binding.root

        val textClock: TextClock = binding.textClock
        textClock.timeZone = "Asia/Jakarta"

        val textDate: TextView = binding.textDate
        textDate.text = getCurrentDate()

        val textView1: TextView = binding.textTemperature
        homeViewModel.textTemperature.observe(viewLifecycleOwner) {
            valueTemp = it
            textView1.text = "$it \u2103"
        }

        val textView2: TextView = binding.textHumidity
        homeViewModel.textHumidity.observe(viewLifecycleOwner) {
            valueHumidity = it
            textView2.text = "$it %"
        }

        val textView3: TextView = binding.textUltraviolet
        homeViewModel.textUltraviolet.observe(viewLifecycleOwner) {
            valueUltraviolet = it
            textView3.text = "$it mw/cm\u00B2"
        }

        val textView4: TextView = binding.textAtmosphere
        homeViewModel.textAtmosphere.observe(viewLifecycleOwner) {
            valueAtmosphere = it
            textView4.text = "$it hpa"
        }

        val textView5: TextView = binding.textRain
        homeViewModel.textRain.observe(viewLifecycleOwner) {
            valueRain = it
            textView5.text = "$it mm"
        }

        val textView6: TextView = binding.textWater
        homeViewModel.textWater.observe(viewLifecycleOwner) {
            valueWater = it
            textView6.text = "$it %"
        }

        val textView7: TextView = binding.textWind
        homeViewModel.textWind.observe(viewLifecycleOwner) {
            valueWind = it
            textView7.text = "$it m/s"
        }

        homeViewModel.textInfo.observe(viewLifecycleOwner) {
            info(it)
        }

        homeViewModel.textResp.observe(viewLifecycleOwner) {
            it.getContentIfNotHandled()?.let { toastText ->
                Toast.makeText(requireContext(), toastText, Toast.LENGTH_LONG).show()
            }
        }

        val resetRain = binding.imageWeather
        resetRain.setOnClickListener {
            homeViewModel.resetRain(valueTemp, valueHumidity, valueUltraviolet, valueAtmosphere, valueRain, valueWater, valueWind, requireContext())
        }

        val job = CoroutineScope(Dispatchers.IO).launchPeriodicAsync(15000) {
            homeViewModel.readWeather(requireContext())
        }
        job.isActive

        return root
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    @SuppressLint("SimpleDateFormat")
    private fun getCurrentDate(): String {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val current = LocalDateTime.now()
            val formatter = DateTimeFormatter.ofPattern("dd MMM yyyy")
            return current.format(formatter)
        } else {
            val date = Date()
            val formatter = SimpleDateFormat("dd MMM yyyy")
            return formatter.format(date)
        }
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

    private fun info(kode: Int) {
        when (kode) {
            0 -> {
                binding.llInfo.setBackgroundColor(ContextCompat.getColor(requireContext(), R.color.green_jade))
                binding.tvInfo.text = resources.getString(R.string.cuaca_baik)
                binding.tvInfo.setTextColor(ContextCompat.getColor(requireContext(), R.color.white))
            }
            1 -> {
                binding.llInfo.setBackgroundColor(ContextCompat.getColor(requireContext(), R.color.yellow_green))
                binding.tvInfo.text = resources.getString(R.string.cuaca_sedang)
                binding.tvInfo.setTextColor(ContextCompat.getColor(requireContext(), R.color.black))
            }
            2 -> {
                binding.llInfo.setBackgroundColor(ContextCompat.getColor(requireContext(), R.color.red_crimson))
                binding.tvInfo.text = resources.getString(R.string.cuaca_buruk)
                binding.tvInfo.setTextColor(ContextCompat.getColor(requireContext(), R.color.white))
            }
        }
    }
}