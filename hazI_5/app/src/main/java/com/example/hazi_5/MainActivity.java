package com.example.hazi_5;

import android.graphics.Color;
import android.os.Bundle;
import android.view.ContextMenu;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private ListView listView;
    private CurrencyAdapter adapter;
    private List<Currency> currencies;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;




        });
        listView = findViewById(R.id.listview);
        currencies=new ArrayList<>(Currency.getCurrencies());
        adapter = new CurrencyAdapter(this, currencies);
        listView.setAdapter(adapter);

        registerForContextMenu(listView);



        findViewById(R.id.sort).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Collections.sort(currencies,(a, b)->a.fullName.compareToIgnoreCase(b.fullName));
                adapter.notifyDataSetChanged();


            }
        });


        findViewById(R.id.clear).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                currencies.clear();
                adapter.notifyDataSetChanged();
            }
        });



    }

    @Override
    public void onCreateContextMenu(ContextMenu menu, View v, ContextMenu.ContextMenuInfo menuInfo) {
        super.onCreateContextMenu(menu, v, menuInfo);
        menu.setHeaderTitle("Szín választása");
        menu.add(0, 1, 0, "Piros");
        menu.add(0, 2, 0, "Zöld");
        menu.add(0, 3, 0, "Sárga");
    }

    @Override
    public boolean onContextItemSelected(@NonNull MenuItem item) {

        AdapterView.AdapterContextMenuInfo info=(AdapterView.AdapterContextMenuInfo) item.getMenuInfo();
        int position=info.position;

        if(position<0||position>=currencies.size()){
            return false;
        }
        Currency selectedCurrency=currencies.get(position);

        switch(item.getItemId()){
            case 1:
                selectedCurrency.textColor= Color.RED;
                break;
            case 2:
                selectedCurrency.textColor= Color.GREEN;
                break;
            case 3:
                selectedCurrency.textColor= Color.YELLOW;
                break;
        }

        adapter.notifyDataSetChanged();
        return true;
    }
}