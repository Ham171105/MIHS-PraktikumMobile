package com.example.shoopMIHS.data.model

import com.example.shoopMIHS.R
import com.example.shoopMIHS.util.JualanConstants.BASE_URL

data class Product(
    val id: Int,
    val category_id: Int,
    val name: String,
    val description: String? = null,
    val price: Double,
    val stock: Int,
    val img: String? = null,
    val category: Category? = null
) {
    /** Resolves local placeholder drawable or full remote image URL for Coil AsyncImage. */
    fun resolveImageModel(): Any {
        return if (img.isNullOrBlank() || img == "dummy_product") {
            R.drawable.dummy_product
        } else {
            "${BASE_URL}img/$img"
        }
    }
}
