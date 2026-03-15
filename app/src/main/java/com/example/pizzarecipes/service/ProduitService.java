package com.example.pizzarecipes.service;

import com.example.pizzarecipes.R;
import com.example.pizzarecipes.classes.Produit;
import com.example.pizzarecipes.dao.IDao;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ProduitService implements IDao<Produit> {

    private static ProduitService INSTANCE;
    private final List<Produit> data = new ArrayList<>();

    private ProduitService() {
        seed();
    }

    public static ProduitService getInstance(){
        if(INSTANCE == null)
            INSTANCE = new ProduitService();
        return INSTANCE;
    }

    private void seed() {
        data.add(new Produit("BARBECUED CHICKEN PIZZA", 3, R.drawable.pizza1,"35 min",
                "Chicken, sauce barbecue",
                "Pizza barbecue",
                "Step 1\nStep 2"));

        data.add(new Produit("SPINACH PIZZA", 2, R.drawable.pizza2,"25 min",
                "Spinach, cheese",
                "Pizza aux épinards",
                "Step 1\nStep 2"));

        data.add(new Produit("DEEP DISH PIZZA", 5, R.drawable.pizza3,"40 min",
                "Tomato, cheese",
                "Pizza deep dish",
                "Step 1\nStep 2"));

        data.add(new Produit("MARGHERITA PIZZA", 4, R.drawable.pizza4,"30 min",
                "Tomato, mozzarella, basil",
                "Classic Margherita",
                "Step 1\nStep 2"));

        data.add(new Produit("PEPPERONI PIZZA", 6, R.drawable.pizza5,"35 min",
                "Pepperoni, cheese",
                "Pepperoni delight",
                "Step 1\nStep 2"));

        data.add(new Produit("HAWAIIAN PIZZA", 5, R.drawable.pizza6,"40 min",
                "Ham, pineapple, cheese",
                "Hawaiian pizza",
                "Step 1\nStep 2"));

        data.add(new Produit("VEGGIE PIZZA", 3, R.drawable.pizza7,"30 min",
                "Vegetables, cheese",
                "Healthy veggie",
                "Step 1\nStep 2"));

        data.add(new Produit("MEAT LOVERS PIZZA", 7, R.drawable.pizza8,"45 min",
                "Ham, beef, pepperoni",
                "Meat feast",
                "Step 1\nStep 2"));

        data.add(new Produit("CHEESE PIZZA", 2, R.drawable.pizza9,"25 min",
                "Extra cheese",
                "Cheesy goodness",
                "Step 1\nStep 2"));

        data.add(new Produit("SUPREME PIZZA", 8, R.drawable.pizza10,"50 min",
                "Meat, vegetables, cheese",
                "Supreme pizza",
                "Step 1\nStep 2"));
    }

    @Override
    public Produit create(Produit p){
        data.add(p);
        return p;
    }

    @Override
    public Produit update(Produit p){
        for(int i=0;i<data.size();i++){
            if(data.get(i).getId() == p.getId()){
                data.set(i,p);
                return p;
            }
        }
        return null;
    }

    @Override
    public boolean delete(long id){
        return data.removeIf(x -> x.getId() == id);
    }

    @Override
    public Produit findById(long id){
        for(Produit p : data)
            if(p.getId() == id)
                return p;
        return null;
    }

    @Override
    public List<Produit> findAll(){
        return Collections.unmodifiableList(data);
    }
}