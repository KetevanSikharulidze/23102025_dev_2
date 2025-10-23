package com.example.a23102025_dev_2.menuFragments

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.example.a23102025_dev_2.R
import com.example.a23102025_dev_2.databinding.FragmentHomeBinding
import com.example.a23102025_dev_2.vpFragments.DmMessagesFragment
import com.example.a23102025_dev_2.vpFragments.MainFragment
import com.example.a23102025_dev_2.vpFragments.ViewPagerAdapter
import com.google.android.material.tabs.TabLayoutMediator


class HomeFragment : Fragment() {

    lateinit var binding: FragmentHomeBinding
    var tList = listOf(
        "Home",
        "Dms"
    )
    var fList = listOf(
        MainFragment(),
        DmMessagesFragment()
    )
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentHomeBinding.inflate(layoutInflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) = with(binding) {
        super.onViewCreated(view, savedInstanceState)
        viewPager.adapter = ViewPagerAdapter(requireActivity(), fList)

        TabLayoutMediator(tabLayout, viewPager) {tab,pos ->
            tab.text = tList[pos]

        }.attach()
    }

}