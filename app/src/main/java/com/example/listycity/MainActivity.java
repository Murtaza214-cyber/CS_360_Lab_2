package com.example.listycity;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.Arrays;

public class MainActivity extends AppCompatActivity {

    ListView cityList;
    ArrayAdapter<String> cityAdapter;
    ArrayList<String> dataList;



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        cityList=findViewById(R.id.city_list);
        final EditText addCityField=findViewById((R.id.add_city_field));
        Button addCityButton=findViewById(R.id.add_city_button);
        Button deleteCityButton=findViewById(R.id.delete_city_button);


        String []cities={"Edmonton","Vancouver","Moscow","Sydney","Berlin","Vienna","Tokyo","Beijing","Osaka","New Delhi"};
        dataList=new ArrayList<>();
        dataList.addAll(Arrays.asList(cities));

        cityAdapter=new ArrayAdapter<>( this, R.layout.content,dataList);
        cityList.setAdapter(cityAdapter);

        addCityButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String cityName = addCityField.getText().toString().trim();
                if (!cityName.isEmpty()) {
                    dataList.add(cityName);
                    cityAdapter.notifyDataSetChanged();
                    addCityField.setText("");
                }
            }
        });


        deleteCityButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String cityName = addCityField.getText().toString().trim();

                // Check if the city exists in our list
                if (dataList.contains(cityName)) {
                    dataList.remove(cityName); // Remove by object (string name)
                    cityAdapter.notifyDataSetChanged();
                    addCityField.setText("");
                    Toast.makeText(MainActivity.this, "Deleted: " + cityName, Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(MainActivity.this, "City not found!", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}