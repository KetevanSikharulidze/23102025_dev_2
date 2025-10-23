package com.example.a23102025_dev_2

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.TextView
import androidx.fragment.app.Fragment
import com.example.a23102025_dev_2.databinding.ActivityMainBinding
import com.example.a23102025_dev_2.menuFragments.HomeFragment
import com.example.a23102025_dev_2.menuFragments.ProfileFragment
import com.example.a23102025_dev_2.menuFragments.SearchFragment


class MainActivity : AppCompatActivity() {
    lateinit var binding: ActivityMainBinding


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)

        setContentView(binding.root)
        replaceFragment(HomeFragment())
        binding.bottomNavMenu.setOnItemSelectedListener {
            when(it.itemId) {
                R.id.homeFragment -> {
                    replaceFragment(HomeFragment())
                    true
                }
                R.id.searchFragment -> {
                    replaceFragment(SearchFragment())
                    true
                }
                R.id.profileFragment -> {
                    replaceFragment(ProfileFragment())
                    true
                }
                else -> {
                    replaceFragment(HomeFragment())
                    true
                }
            }

        }

    }

    fun replaceFragment(f:Fragment) {
        supportFragmentManager.beginTransaction().replace(R.id.placeholder, f).commit()
    }
}