package com.example.shoopMIHS

import com.example.shoopMIHS.data.model.Category
import com.example.shoopMIHS.data.model.Product
import com.example.shoopMIHS.util.JualanConstants
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

/** Unit tests for JSON deserialization, category mapping, and product image resolution. */
class ProductModuleTest {

    private val gson = Gson()

    @Test
    fun parseCategoriesAndProductsJson_mapsCategoryCorrectly() {
        val categoriesJson = """
            [
              {"id": 1, "name": "Makanan", "description": "Aneka Makanan Lokal", "products_count": 5},
              {"id": 3, "name": "Kerajinan", "description": "Kerajinan Tangan", "products_count": 5}
            ]
        """.trimIndent()

        val productsJson = """
            [
              {"id": 1, "category_id": 1, "name": "Kripik Singkong", "description": "Kripik gurih", "price": 15000.0, "stock": 50, "img": "produk.jpeg"},
              {"id": 3, "category_id": 1, "name": "Sale Pisang", "description": "Sale pisang manis", "price": 25000.0, "stock": 20, "img": "dummy_product"},
              {"id": 11, "category_id": 3, "name": "Batik Purbalingga", "description": "Kain batik", "price": 150000.0, "stock": 10, "img": "produk.jpeg"}
            ]
        """.trimIndent()

        val categoryType = object : TypeToken<List<Category>>() {}.type
        val productType = object : TypeToken<List<Product>>() {}.type

        val categories: List<Category> = gson.fromJson(categoriesJson, categoryType)
        val products: List<Product> = gson.fromJson(productsJson, productType)

        val mapped = products.map { product ->
            val matched = categories.find { it.id == product.category_id }
            product.copy(category = matched)
        }

        assertEquals(2, categories.size)
        assertEquals(3, mapped.size)
        assertEquals("Makanan", mapped[0].category?.name)
        assertEquals("Kerajinan", mapped[2].category?.name)
        assertNull(products[0].category)
    }

    @Test
    fun resolveImageModel_handlesDummyAndRemoteUrls() {
        val remoteProduct = Product(
            id = 1,
            category_id = 1,
            name = "Kripik Singkong",
            price = 15000.0,
            stock = 50,
            img = "produk.jpeg"
        )
        val dummyProduct = Product(
            id = 3,
            category_id = 1,
            name = "Sale Pisang",
            price = 25000.0,
            stock = 20,
            img = "dummy_product"
        )

        assertEquals("${JualanConstants.BASE_URL}img/produk.jpeg", remoteProduct.resolveImageModel())
        assertEquals(R.drawable.dummy_product, dummyProduct.resolveImageModel())
    }
}

