package com.example.mycity.data.source

import com.example.mycity.R
import com.example.mycity.data.model.Recommendation

class RecommendationDatasource {
    val listOfRecommendations = listOf(
        /* -------------- Coffee Shops (CategoryId = 1) -----------------*/
        Recommendation(
            imageId = R.drawable.sierra,
            titleId = R.string.coffe_shop_title_1,
            desId = R.string.coffe_shop_detail_1,
            categoryId = 1
        ),
        Recommendation(
            imageId = R.drawable.adriano,
            titleId = R.string.coffe_shop_title_2,
            desId = R.string.coffe_shop_detail_2,
            categoryId = 1
        ),
        Recommendation(
            imageId = R.drawable.bublik,
            titleId = R.string.coffe_shop_title_3,
            desId = R.string.coffe_shop_detail_3,
            categoryId = 1
        ),
        /* -------------- Restaurants (CategoryId = 2) -----------------*/
        Recommendation(
            imageId = R.drawable.navat,
            titleId = R.string.restaurant_title_1,
            desId = R.string.restaurant_detail_1,
            categoryId = 2
        ),
        Recommendation(
            imageId = R.drawable.faiza,
            titleId = R.string.restaurant_title_2,
            desId = R.string.restaurant_detail_2,
            categoryId = 2
        ),
        Recommendation(
            imageId = R.drawable.arzu,
            titleId = R.string.restaurant_title_3,
            desId = R.string.restaurant_detail_3,
            categoryId = 2
        ),
        /* ---------- Kid-Friendly Places (CategoryId = 3) -------------*/
        Recommendation(
            imageId = R.drawable.luna_park,
            titleId = R.string.kid_friendly_place_title_1,
            desId = R.string.kid_friendly_place_detail_1,
            categoryId = 3
        ),
        Recommendation(
            imageId = R.drawable.magic_city,
            titleId = R.string.kid_friendly_place_title_2,
            desId = R.string.kid_friendly_place_detail_2,
            categoryId = 3
        ),
        Recommendation(
            imageId = R.drawable.ala_too_waterpark,
            titleId = R.string.kid_friendly_place_title_3,
            desId = R.string.kid_friendly_place_detail_3,
            categoryId = 3
        ),
        /* -------------- Parks (CategoryId = 4) -----------------*/
        Recommendation(
            imageId = R.drawable.panfilov_park,
            titleId = R.string.park_title_1,
            desId = R.string.park_detail_1,
            categoryId = 4
        ),
        Recommendation(
            imageId = R.drawable.erkindik,
            titleId = R.string.park_title_2,
            desId = R.string.park_detail_2,
            categoryId = 4
        ),
        /* Ататюрк / Южные ворота */
        Recommendation(
            imageId = R.drawable.ataturk_park,
            titleId = R.string.park_title_3,
            desId = R.string.park_detail_3,
            categoryId = 4
        ),
        /* ---------- Shopping Centers (CategoryId = 5) -------------*/
        Recommendation(
            imageId = R.drawable.asia_mall,
            titleId = R.string.shopping_center_title_1,
            desId = R.string.shopping_center_detail_1,
            categoryId = 5
        ),
        Recommendation(
            imageId = R.drawable.bishkek_park,
            titleId = R.string.shopping_center_title_2,
            desId = R.string.shopping_center_detail_2,
            categoryId = 5
        ),
        Recommendation(
            imageId = R.drawable.dordoi_plaza,
            titleId = R.string.shopping_center_title_3,
            desId = R.string.shopping_center_detail_3,
            categoryId = 5
        ),
    )
}