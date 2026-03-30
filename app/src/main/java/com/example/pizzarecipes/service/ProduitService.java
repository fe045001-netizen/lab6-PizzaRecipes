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
        seed(); // préremplissage
    }

    public static ProduitService getInstance() {
        if (INSTANCE == null) {
            INSTANCE = new ProduitService();
        }
        return INSTANCE;
    }


    private void seed() {



            data.add(new Produit("BARBECUED CHICKEN PIZZA", 3, R.drawable.pizza1, "35 min",
                    "- Chicken\n- Barbecue sauce\n- Cheese",
                    "Pizza barbecue rapide.",
                    "STEP 1: Griller\nSTEP 2: Cuire"));

            data.add(new Produit("BRUSCHETTA PIZZA", 5, R.drawable.pizza2, "35 min",
                    "- Sausage\n- Tomato\n- Cheese",
                    "Pizza italienne savoureuse.",
                    "STEP 1: Cuire viande\nSTEP 2: Ajouter tomates"));

            data.add(new Produit("SPINACH PIZZA", 2, R.drawable.pizza3, "25 min",
                    "- Spinach\n- Cheese",
                    "Pizza végétarienne.",
                    "STEP 1: Préparer pâte\nSTEP 2: Cuire"));

            data.add(new Produit("DEEP-DISH SAUSAGE PIZZA", 8, R.drawable.pizza4, "45 min",
                    "- Dough\n- Sausage\n- Cheese",
                    "Pizza épaisse.",
                    "STEP 1: Préparer\nSTEP 2: Cuire"));

            data.add(new Produit("HOMEMADE PIZZA", 4, R.drawable.pizza5, "50 min",
                    "- Flour\n- Meat\n- Sauce",
                    "Pizza maison.",
                    "STEP 1: Préparer\nSTEP 2: Cuire"));

            data.add(new Produit("PESTO CHICKEN PIZZA", 3, R.drawable.pizza6, "50 min",
                    "- Chicken\n- Pesto",
                    "Pizza au pesto.",
                    "STEP 1: Cuire\nSTEP 2: Ajouter pesto"));

            data.add(new Produit("LOADED MEXICAN PIZZA", 3, R.drawable.pizza7, "30 min",
                    "- Beans\n- Tomato",
                    "Pizza mexicaine.",
                    "STEP 1: Préparer\nSTEP 2: Cuire"));

            data.add(new Produit("BACON CHEESEBURGER PIZZA", 2, R.drawable.pizza8, "20 min",
                    "- Beef\n- Bacon",
                    "Pizza burger.",
                    "STEP 1: Cuire viande\nSTEP 2: Ajouter fromage"));

            data.add(new Produit("PIZZA MARGHERITA", 1, R.drawable.pizza9, "30 min",
                    "- Tomato\n- Mozzarella",
                    "Pizza classique.",
                    "STEP 1: Préparer pâte\nSTEP 2: Cuire"));

            data.add(new Produit("PEPPERONI-SAUSAGE STUFFED PIZZA", 5, R.drawable.pizza10, "45 min",
                    "- Pepperoni\n- Cheese",
                    "Pizza farcie.",
                    "STEP 1: Préparer\nSTEP 2: Cuire"));
        }


    @Override
    public Produit create(Produit p) {
        data.add(p);
        return p;
    }

    @Override
    public Produit update(Produit p) {
        for (int i = 0; i < data.size(); i++) {
            if (data.get(i).getId() == p.getId()) {
                data.set(i, p);
                return p;
            }
        }
        return null;
    }


    @Override
    public boolean delete(long id) {
        return data.removeIf(x -> x.getId() == id);
    }


    @Override
    public Produit findById(long id) {
        for (Produit p : data) {
            if (p.getId() == id) return p;
        }
        return null;
    }


    @Override
    public List<Produit> findAll() {
        return Collections.unmodifiableList(data);
    }
}