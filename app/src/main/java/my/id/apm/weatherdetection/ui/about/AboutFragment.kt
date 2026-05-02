package my.id.apm.weatherdetection.ui.about

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.animation.Animation
import android.view.animation.AnimationUtils
import android.widget.ImageView
import android.widget.TextView
import androidx.core.net.toUri
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import my.id.apm.weatherdetection.R
import my.id.apm.weatherdetection.databinding.FragmentAboutBinding


class AboutFragment : Fragment() {

    private var animation: Animation? = null
    private var _binding: FragmentAboutBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?,
    ): View {
        val aboutViewModel =
            ViewModelProvider(this)[AboutViewModel::class.java]

        _binding = FragmentAboutBinding.inflate(inflater, container, false)
        val root: View = binding.root

        animation = AnimationUtils.loadAnimation(requireContext(), R.anim.anim_scale)

        val textPageAbout: TextView = binding.tvPageAbout
        aboutViewModel.textPageAbout.observe(viewLifecycleOwner) {
            textPageAbout.text = it
        }

        val imageLink1: ImageView = binding.ivLinkAbout1
        imageLink1.setOnClickListener {
            imageLink1.startAnimation(animation)
            showLoading(true)
            openWebPage(resources.getString(R.string.link_deosa))
            showLoading(false)
        }

        val imageLink2: ImageView = binding.ivLinkAbout2
        imageLink2.setOnClickListener {
            imageLink2.startAnimation(animation)
            showLoading(true)
            openWebPage(resources.getString(R.string.link_yopy))
            showLoading(false)
        }

        val imageLink3: ImageView = binding.ivLinkAbout3
        imageLink3.setOnClickListener {
            imageLink3.startAnimation(animation)
            showLoading(true)
            openWebPage(resources.getString(R.string.link_maria))
            showLoading(false)
        }

        return root
    }

    private fun openWebPage(url: String) {
        startActivity(Intent(Intent.ACTION_VIEW, url.toUri()))
    }

    private fun showLoading(isLoading: Boolean) {
        binding.progressBarAbout.visibility = if (isLoading) View.VISIBLE else View.GONE
    }
}