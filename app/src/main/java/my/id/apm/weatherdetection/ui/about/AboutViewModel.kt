package my.id.apm.weatherdetection.ui.about

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class AboutViewModel : ViewModel() {
    private val _textPageAbout = MutableLiveData<String>().apply {
        value = "Tentang Aplikasi"
    }
    val textPageAbout: LiveData<String> = _textPageAbout
}