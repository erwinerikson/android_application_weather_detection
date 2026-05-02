package my.id.apm.weatherdetection.networks

import my.id.apm.weatherdetection.BuildConfig

@Suppress("unused", "RedundantSuppression")
class Constants {

    companion object {
        private const val ROOT_URL: String = BuildConfig.ROOT_URL
        const val URL_API_READ: String = ROOT_URL + "feeds.json?results=1"
        const val URL_WIDGETS: String = ROOT_URL + "widgets/"
        const val URL_FIELDS: String = ROOT_URL + "fields/"
        const val URL_RESET: String = "https://api.thingspeak.com/update.json"
        const val API_KEY: String = BuildConfig.API_KEY
    }
}