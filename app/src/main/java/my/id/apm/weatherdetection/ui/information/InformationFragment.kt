package my.id.apm.weatherdetection.ui.information

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.animation.Animation
import android.view.animation.AnimationUtils
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AlertDialog
import androidx.core.net.toUri
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import my.id.apm.weatherdetection.R
import my.id.apm.weatherdetection.databinding.FragmentInformationBinding


class InformationFragment : Fragment() {

    private var animation: Animation? = null
    private var _binding: FragmentInformationBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?,
    ): View {
        val informationViewModel =
            ViewModelProvider(this)[InformationViewModel::class.java]

        _binding = FragmentInformationBinding.inflate(inflater, container, false)
        val root: View = binding.root

        animation = AnimationUtils.loadAnimation(requireContext(), R.anim.anim_scale)

        val textPageInfo: TextView = binding.tvPageInfo
        informationViewModel.textPageInfo.observe(viewLifecycleOwner) {
            textPageInfo.text = it
        }

        val imageInfo1: ImageView = binding.ivLogoInfo1
        imageInfo1.setImageResource(R.drawable.logo_bmkg)

        val textTitleInfo1: TextView = binding.tvTitleInfo1
        textTitleInfo1.text = resources.getString(R.string.stasiun_meteorologi)

        val textAddressInfo1: TextView = binding.tvAddressInfo1
        textAddressInfo1.text = resources.getString(R.string.alamat_stasiun_meteorologi)

        val textTelpInfo1: TextView = binding.tvTelpInfo1
        textTelpInfo1.text = resources.getString(R.string.telp_0778_761401)

        val imgButtonInfo1: ImageButton = binding.ibCallInfo1
        imgButtonInfo1.setImageResource(R.drawable.ic_telepon)
        imgButtonInfo1.setOnClickListener {
            imgButtonInfo1.startAnimation(animation)
            call(
                resources.getString(R.string.telepon_bmkg),
                resources.getString(R.string.nomor_telepon_bmkg)
            )
        }

        val imageInfo2: ImageView = binding.ivLogoInfo2
        imageInfo2.setImageResource(R.drawable.logo_basarnas)

        val textTitleInfo2: TextView = binding.tvTitleInfo2
        textTitleInfo2.text = resources.getString(R.string.pos_sar_batam)

        val textAddressInfo2: TextView = binding.tvAddressInfo2
        textAddressInfo2.text = resources.getString(R.string.alamat_pos_sar_batam)

        val textTelpInfo2: TextView = binding.tvTelpInfo2
        textTelpInfo2.text = resources.getString(R.string.telp_0778_325265)

        val imgButtonInfo2: ImageButton = binding.ibCallInfo2
        imgButtonInfo2.setImageResource(R.drawable.ic_telepon)
        imgButtonInfo2.setOnClickListener {
            imgButtonInfo2.startAnimation(animation)
            call(
                resources.getString(R.string.telepon_sar),
                resources.getString(R.string.nomor_telepon_sar)
            )
        }

        return root
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    private fun call(title: String, telp: String) {
        val alertDialogBuilder: AlertDialog.Builder = AlertDialog.Builder(requireContext())
        alertDialogBuilder
            .setTitle(title)
            .setMessage("Klik Ya untuk melanjutkan!")
            .setIcon(R.mipmap.ic_launcher)
            .setCancelable(false)
            .setPositiveButton("Ya") { _, _ ->
                val toDial = "tel:$telp"
                startActivity(Intent(Intent.ACTION_DIAL, toDial.toUri()))
            }
            .setNeutralButton("Batal") { dialog, _ -> dialog.cancel() }
        val alertDialog: AlertDialog = alertDialogBuilder.create()
        alertDialog.show()
    }
}