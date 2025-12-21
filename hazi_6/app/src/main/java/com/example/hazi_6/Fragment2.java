package com.example.hazi_6;

import android.app.Activity;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListView;
import androidx.fragment.app.Fragment;

import java.util.ArrayList;
import java.util.List;

public class Fragment2 extends Fragment {

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment2, container, false);

        ListView listView = view.findViewById(R.id.fragment2_listview);

        List<Currency> currencies = new ArrayList<>();
        currencies = Currency.getCurrencies();

        CurrencyAdapter adapter = new CurrencyAdapter((Activity) getContext(), currencies);

        listView.setAdapter(adapter);
        return view;
    }
}