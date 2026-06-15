package com.example.flash.ui.data
import com.example.flash.R

object DataSource {

    fun loadCategories() : List<Categories>{
        return listOf<Categories>(
            Categories(R.string.fresh_fruits, R.drawable.fruits),
            Categories(R.string.munchies, R.drawable.munchies),
            Categories(R.string.bread_biscuit, R.drawable.bread),
            Categories(R.string.packaged_food, R.drawable.packaged),
            Categories(R.string.sweet_tooth, R.drawable.sweet),
            Categories(R.string.vegetables, R.drawable.vegetables),
            Categories(R.string.beverages, R.drawable.beverages),
            Categories(R.string.bath_body, R.drawable.bath_body),
            Categories(R.string.kitchen_essentials, R.drawable.kitchen),
            Categories(R.string.cleaning_essentials, R.drawable.cleaning),
            Categories(R.string.pet_food, R.drawable.petcare),
            Categories(R.string.stationery, R.drawable.stationery)

        )
    }

}