package com.example.mycash

import android.view.View
import com.example.mycash.databinding.ActivityRegistrationBinding

fun selectingProfileIcon(binding: ActivityRegistrationBinding){
binding.apply {
    iconSelection.icon1.root.setOnClickListener {
        iconSelection.root.visibility = View.GONE
        creatingAnAccount.root.visibility = View.VISIBLE
        creatingAnAccount.iconLogo.imageView.setImageResource(R.drawable.user_icon_2)
    }
    iconSelection.icon2.root.setOnClickListener {
        iconSelection.root.visibility = View.GONE
        creatingAnAccount.root.visibility = View.VISIBLE
        creatingAnAccount.iconLogo.imageView.setImageResource(R.drawable.user_icon_3)
    }

    iconSelection.icon3.root.setOnClickListener {
        iconSelection.root.visibility = View.GONE
        creatingAnAccount.root.visibility = View.VISIBLE
        creatingAnAccount.iconLogo.imageView.setImageResource(R.drawable.user_icon_4)
    }

    iconSelection.icon4.root.setOnClickListener {
        iconSelection.root.visibility = View.GONE
        creatingAnAccount.root.visibility = View.VISIBLE
        creatingAnAccount.iconLogo.imageView.setImageResource(R.drawable.user_icon_5)
    }

    iconSelection.icon5.root.setOnClickListener {
        iconSelection.root.visibility = View.GONE
        creatingAnAccount.root.visibility = View.VISIBLE
        creatingAnAccount.iconLogo.imageView.setImageResource(R.drawable.user_icon_6)
    }

    iconSelection.icon6.root.setOnClickListener {
        iconSelection.root.visibility = View.GONE
        creatingAnAccount.root.visibility = View.VISIBLE
        creatingAnAccount.iconLogo.imageView.setImageResource(R.drawable.user_icon_7)
    }

    iconSelection.icon7.root.setOnClickListener {
        iconSelection.root.visibility = View.GONE
        creatingAnAccount.root.visibility = View.VISIBLE
        creatingAnAccount.iconLogo.imageView.setImageResource(R.drawable.user_icon_1)
    }
}
}