package my.id.apm.weatherdetection.ui.information

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class InformationViewModel : ViewModel() {

    private val _textPageInfo = MutableLiveData<String>().apply {
        value = "Informasi"
    }
    val textPageInfo: LiveData<String> = _textPageInfo
}