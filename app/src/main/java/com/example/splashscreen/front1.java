package com.example.splashscreen;

import adapter.RecyclerViewAdapter;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageButton;
import androidx.appcompat.widget.SearchView;
import android.widget.TextView;
import android.widget.ImageView;

import java.util.Arrays;
import java.util.List;

public class front1 extends AppCompatActivity {

    TextView btnAll, btnMen, btnWomen, btnKids;
    SearchView searchView;
    ImageButton btnCategories;
    ImageView accountIcon;   // <<--- NEW

    View underlineAll, underlineMen, underlineWomen, underlineKids;

    RecyclerView recyclerView;
    RecyclerViewAdapter adapter;

    List<Product> allList;
    List<Product> menList;
    List<Product> womenList;
    List<Product> kidsList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_front1);

        btnAll = findViewById(R.id.btnAll);
        btnMen = findViewById(R.id.btnMen);
        btnWomen = findViewById(R.id.btnWomen);
        btnKids = findViewById(R.id.btnKids);
        searchView = findViewById(R.id.searchView);
        btnCategories = findViewById(R.id.imageButton3);

        // ⭐ Find Account Icon
        accountIcon = findViewById(R.id.accountIcon);

        underlineAll = findViewById(R.id.underlineAll);
        underlineMen = findViewById(R.id.underlineMen);
        underlineWomen = findViewById(R.id.underlineWomen);
        underlineKids = findViewById(R.id.underlineKids);

        recyclerView = findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(
                new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)
        );

        // ---- All Tab ----
        allList = Arrays.asList(
                new Product("Fashion", R.drawable.fashion21),
                new Product("Footwear", R.drawable.shoes22),
                new Product("Extras", R.drawable.extras),
                new Product("Beauty", R.drawable.beauty23)
        );

        // ---- Men Tab ----
        menList = Arrays.asList(
                new Product("Casual", R.drawable.casual24),
                new Product("Sports", R.drawable.sports25),
                new Product("Watch", R.drawable.watch),
                new Product("Grooming", R.drawable.grooming)
        );

        // ---- Women Tab ----
        womenList = Arrays.asList(
                new Product("Western", R.drawable.western55),
                new Product("Footwear", R.drawable.footwear11),
                new Product("Jewellery", R.drawable.jewellery0),
                new Product("Beauty", R.drawable.beauty)
        );

        // ---- Kids Tab ----
        kidsList = Arrays.asList(
                new Product("Girls", R.drawable.girl),
                new Product("Boys", R.drawable.boy),
                new Product("Infants", R.drawable.infants),
                new Product("Teens", R.drawable.teen)
        );

        adapter = new RecyclerViewAdapter(allList);
        recyclerView.setAdapter(adapter);

        showAll();

        btnAll.setOnClickListener(v -> {
            showAll();
            adapter.updateList(allList);
        });

        btnMen.setOnClickListener(v -> {
            showMen();
            adapter.updateList(menList);
        });

        btnWomen.setOnClickListener(v -> {
            showWomen();
            adapter.updateList(womenList);
        });

        btnKids.setOnClickListener(v -> {
            showKids();
            adapter.updateList(kidsList);
        });

        btnCategories.setOnClickListener(v ->
                startActivity(new Intent(front1.this, front2.class))
        );

        // -------------------------
        //   SEARCH BAR CLICK EVENT
        // -------------------------
        searchView.setIconifiedByDefault(false);
        searchView.setQueryHint("Search...");

        searchView.clearFocus();

        searchView.setOnQueryTextFocusChangeListener((v, hasFocus) -> {
            if (hasFocus) {
                startActivity(new Intent(front1.this, SearchActivity.class));
            }
        });

        searchView.setOnClickListener(v ->
                startActivity(new Intent(front1.this, SearchActivity.class))
        );

        ImageButton cartBtn = findViewById(R.id.imageButton6);
        cartBtn.setOnClickListener(v -> {
            Intent intent = new Intent(front1.this, shopcartf4.class);
            startActivity(intent);
        });

        // ⭐⭐ ACCOUNT ICON CLICK EVENT ⭐⭐
        accountIcon.setOnClickListener(v -> {
            Intent intent = new Intent(front1.this, accountloginf3.class);
            startActivity(intent);
        });
    }

    private void showAll() {
        underlineAll.setVisibility(View.VISIBLE);
        underlineMen.setVisibility(View.GONE);
        underlineWomen.setVisibility(View.GONE);
        underlineKids.setVisibility(View.GONE);
    }

    private void showMen() {
        underlineAll.setVisibility(View.GONE);
        underlineMen.setVisibility(View.VISIBLE);
        underlineWomen.setVisibility(View.GONE);
        underlineKids.setVisibility(View.GONE);
    }

    private void showWomen() {
        underlineAll.setVisibility(View.GONE);
        underlineMen.setVisibility(View.GONE);
        underlineWomen.setVisibility(View.VISIBLE);
        underlineKids.setVisibility(View.GONE);
    }

    private void showKids() {
        underlineAll.setVisibility(View.GONE);
        underlineMen.setVisibility(View.GONE);
        underlineWomen.setVisibility(View.GONE);
        underlineKids.setVisibility(View.VISIBLE);
    }
}
