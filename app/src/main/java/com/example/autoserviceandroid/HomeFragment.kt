package com.example.autoserviceandroid

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.viewpager2.widget.ViewPager2
import com.google.android.material.tabs.TabLayout
import com.google.android.material.tabs.TabLayoutMediator

class HomeFragment : Fragment() {

    private lateinit var vpPromo: ViewPager2
    private lateinit var tlIndicator: TabLayout

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_home, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        initViews(view)
        setupPromoSlider()
        setupMenuClickListeners(view)
        setupHeaderClickListeners(view)

        view.findViewById<TextView>(R.id.tvLihatSemuaPromo).setOnClickListener {
            startActivity(Intent(requireContext(), PromoActivity::class.java))
        }

        view.findViewById<TextView>(R.id.tvLihatSemuaBengkel).setOnClickListener {
            startActivity(Intent(requireContext(), WorkshopListActivity::class.java))
        }

        view.findViewById<View>(R.id.cvBengkelSample).setOnClickListener {
            val intent = Intent(requireContext(), WorkshopDetailActivity::class.java)
            startActivity(intent)
        }
    }

    private fun setupHeaderClickListeners(view: View) {
        view.findViewById<View>(R.id.ivNotification).setOnClickListener {
            startActivity(Intent(requireContext(), NotificationActivity::class.java))
        }

        view.findViewById<View>(R.id.llLocationSelector).setOnClickListener {
            startActivity(Intent(requireContext(), LocationPickerActivity::class.java))
        }

        view.findViewById<View>(R.id.llSearchBar).setOnClickListener {
            startActivity(Intent(requireContext(), SearchActivity::class.java))
        }
    }

    private fun initViews(view: View) {
        vpPromo = view.findViewById(R.id.vpPromo)
        tlIndicator = view.findViewById(R.id.tlIndicator)
    }

    private fun setupMenuClickListeners(view: View) {
        view.findViewById<LinearLayout>(R.id.btnMenuBooking).setOnClickListener {
            // Navigate to Booking fragment in Dashboard
            (activity as? DashboardActivity)?.findViewById<View>(R.id.llNavBooking)?.performClick()
        }

        view.findViewById<LinearLayout>(R.id.btnMenuBengkel).setOnClickListener {
            startActivity(Intent(requireContext(), WorkshopListActivity::class.java))
        }

        view.findViewById<LinearLayout>(R.id.btnMenuHistory).setOnClickListener {
            // Navigate to History fragment in Dashboard
            (activity as? DashboardActivity)?.findViewById<View>(R.id.llNavHistory)?.performClick()
        }

        view.findViewById<LinearLayout>(R.id.btnMenuPayment).setOnClickListener {
            startActivity(Intent(requireContext(), PaymentMethodActivity::class.java))
        }

        view.findViewById<LinearLayout>(R.id.btnMenuPromo).setOnClickListener {
            startActivity(Intent(requireContext(), PromoActivity::class.java))
        }

        view.findViewById<LinearLayout>(R.id.btnMenuHelp).setOnClickListener {
            startActivity(Intent(requireContext(), HelpCenterActivity::class.java))
        }
    }

    private fun setupPromoSlider() {
        val promos = listOf(
            Promo(
                percentage = "20%",
                description = "Semua jenis servis",
                label = "DISKON SERVIS",
                imageRes = R.drawable.img_promo_service
            ),
            Promo(
                percentage = "30%",
                description = "Khusus ganti oli",
                label = "DISKON OLI",
                imageRes = R.drawable.img_promo_oil
            ),
            Promo(
                percentage = "15%",
                description = "Servis AC rutin",
                label = "DISKON AC",
                imageRes = R.drawable.img_promo_ac
            )
        )

        val adapter = PromoAdapter(promos)
        vpPromo.adapter = adapter

        // Carousel Effect Configuration
        vpPromo.offscreenPageLimit = 3
        
        vpPromo.post {
            // Ensure the internal RecyclerView doesn't clip children
            val recyclerView = vpPromo.getChildAt(0) as? androidx.recyclerview.widget.RecyclerView
            recyclerView?.apply {
                clipChildren = false
                clipToPadding = false
                overScrollMode = View.OVER_SCROLL_NEVER
            }

            val compositePageTransformer = androidx.viewpager2.widget.CompositePageTransformer()
            compositePageTransformer.addTransformer(androidx.viewpager2.widget.MarginPageTransformer(16))
            compositePageTransformer.addTransformer { page, position ->
                val r = 1 - kotlin.math.abs(position)
                page.scaleY = 0.9f + (r * 0.1f)
                page.alpha = 0.5f + (r * 0.5f)
            }
            vpPromo.setPageTransformer(compositePageTransformer)

            // Setup Indicator after ViewPager2 is ready
            TabLayoutMediator(tlIndicator, vpPromo) { _, _ -> }.attach()
        }
    }
}


