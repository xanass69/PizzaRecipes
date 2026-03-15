package com.example.pizzarecipes

import android.content.Intent
import android.os.Bundle
import android.widget.ListView
import androidx.appcompat.app.AppCompatActivity
import com.example.pizzarecipes.adapter.PizzaAdapter
import com.example.pizzarecipes.classes.Produit
import com.example.pizzarecipes.service.ProduitService
import com.example.pizzarecipes.ui.PizzaDetailActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_list_pizza)

        val listView = findViewById<ListView>(R.id.lvPizzas)

        // get pizzas from service
        val pizzas: List<Produit> = ProduitService.getInstance().findAll()

        val adapter = PizzaAdapter(this, pizzas)
        listView.adapter = adapter

        listView.setOnItemClickListener { _, _, position, id ->

            val intent = Intent(this, PizzaDetailActivity::class.java)
            intent.putExtra("pizza_id", id)

            startActivity(intent)
        }
    }
}