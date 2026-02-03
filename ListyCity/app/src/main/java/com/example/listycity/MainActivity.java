package com.example.listycity;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.Arrays;

public class MainActivity extends AppCompatActivity {

    private ListView cityList;
    private Button btnAddCity, btnDeleteCity;

    private ArrayAdapter<String> cityAdapter;
    private ArrayList<String> dataList;

    private int selectedIndex = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        cityList = findViewById(R.id.city_list);
        btnAddCity = findViewById(R.id.btn_add_city);
        btnDeleteCity = findViewById(R.id.btn_delete_city);

        String[] cities = {"Edmonton", "Vancouver", "Moscow", "Sydney", "Berlin",
                "Vienna", "Tokyo", "Beijing", "Osaka", "New Delhi"};

        dataList = new ArrayList<>(Arrays.asList(cities));

        // Best choice: supports highlight when selected
        cityAdapter = new ArrayAdapter<>(this,
                android.R.layout.simple_list_item_activated_1,
                dataList);

        cityList.setAdapter(cityAdapter);
        cityList.setChoiceMode(ListView.CHOICE_MODE_SINGLE);

        cityList.setOnItemClickListener((parent, view, position, id) -> {
            selectedIndex = position;
            cityList.setItemChecked(position, true);
        });

        btnAddCity.setOnClickListener(v -> showAddCityDialog());

        btnDeleteCity.setOnClickListener(v -> {
            if (selectedIndex == -1) {
                Toast.makeText(this, "Tap a city first", Toast.LENGTH_SHORT).show();
                return;
            }

            dataList.remove(selectedIndex);
            selectedIndex = -1;
            cityList.clearChoices();
            cityAdapter.notifyDataSetChanged();
        });
    }

    private void showAddCityDialog() {
        EditText input = new EditText(this);
        input.setHint("City name");

        new AlertDialog.Builder(this)
                .setTitle("Add City")
                .setView(input)
                .setPositiveButton("CONFIRM", (dialog, which) -> {
                    String newCity = input.getText().toString().trim();

                    if (newCity.isEmpty()) {
                        Toast.makeText(this, "City name can't be empty", Toast.LENGTH_SHORT).show();
                        return;
                    }

                    if (dataList.contains(newCity)) {
                        Toast.makeText(this, "City already exists", Toast.LENGTH_SHORT).show();
                        return;
                    }

                    dataList.add(newCity);
                    cityAdapter.notifyDataSetChanged();
                    cityList.smoothScrollToPosition(dataList.size() - 1);
                })
                .setNegativeButton("CANCEL", null)
                .show();
    }
}