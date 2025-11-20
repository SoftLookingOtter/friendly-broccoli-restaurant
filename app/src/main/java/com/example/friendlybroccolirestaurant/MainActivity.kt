package com.example.friendlybroccolirestaurant

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView

class MainActivity : AppCompatActivity() {

    data class Dish(
        val title: String,
        val description: String,
        val imageResId: Int
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Knappar
        val btnStarters: Button = findViewById(R.id.btnStarters)
        val btnMains: Button = findViewById(R.id.btnMains)
        val btnDesserts: Button = findViewById(R.id.btnDesserts)

        // Bild + text för 3 rätter
        val imgDish1: ImageView = findViewById(R.id.imgDish1)
        val imgDish2: ImageView = findViewById(R.id.imgDish2)
        val imgDish3: ImageView = findViewById(R.id.imgDish3)

        val tvDish1Title: TextView = findViewById(R.id.tvDish1Title)
        val tvDish2Title: TextView = findViewById(R.id.tvDish2Title)
        val tvDish3Title: TextView = findViewById(R.id.tvDish3Title)

        val tvDish1Desc: TextView = findViewById(R.id.tvDish1Desc)
        val tvDish2Desc: TextView = findViewById(R.id.tvDish2Desc)
        val tvDish3Desc: TextView = findViewById(R.id.tvDish3Desc)

        // DATA – riktiga rätter med bild, namn och kort beskrivning
        val starters = listOf(
            Dish(
                title = "Friendly Broccoli Bites",
                description = "Krispiga broccolibollar med vitlöksdipp.",
                imageResId = R.drawable.starter_bites
            ),
            Dish(
                title = "Green Goodness Soup",
                description = "Krämig broccolisoppa med grädde och parmesan.",
                imageResId = R.drawable.starter_soup
            ),
            Dish(
                title = "Broccoli Bruschetta",
                description = "Rostat bröd toppat med broccoli, tomat och basilika.",
                imageResId = R.drawable.starter_bruschetta
            )
        )

        val mains = listOf(
            Dish(
                title = "Broccoli Power Burger",
                description = "Vegetarisk burgare med broccolibiff och avokadokräm.",
                imageResId = R.drawable.main_burger
            ),
            Dish(
                title = "Creamy Broccoli Pasta",
                description = "Pasta i krämig sås med broccoli och citron.",
                imageResId = R.drawable.main_pasta
            ),
            Dish(
                title = "Friendly Broccoli Bowl",
                description = "Ris, ugnsrostad broccoli, kikärtor och yoghurtsås.",
                imageResId = R.drawable.main_bowl
            )
        )

        val desserts = listOf(
            Dish(
                title = "Choco-Broc Brownie",
                description = "Saftig brownie med hemlig broccolingrediens.",
                imageResId = R.drawable.dessert_brownie
            ),
            Dish(
                title = "Green Vanilla Ice Dream",
                description = "Vaniljglass med lime, mynta och gröna strössel.",
                imageResId = R.drawable.dessert_icecream
            ),
            Dish(
                title = "Cheesecake à la Broccoli",
                description = "Mild cheesecake med grönt dekortäcke (utan broccolsmak!).",
                imageResId = R.drawable.dessert_cheesecake
            )
        )


        fun showDishes(d: List<Dish>) {
            tvDish1Title.text = d[0].title
            tvDish1Desc.text = d[0].description
            imgDish1.setImageResource(d[0].imageResId)

            tvDish2Title.text = d[1].title
            tvDish2Desc.text = d[1].description
            imgDish2.setImageResource(d[1].imageResId)

            tvDish3Title.text = d[2].title
            tvDish3Desc.text = d[2].description
            imgDish3.setImageResource(d[2].imageResId)
        }

        btnStarters.setOnClickListener { showDishes(starters) }
        btnMains.setOnClickListener { showDishes(mains) }
        btnDesserts.setOnClickListener { showDishes(desserts) }

        // Startläge
        showDishes(starters)
    }
}
