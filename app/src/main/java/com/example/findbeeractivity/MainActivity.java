package com.example.findbeeractivity;

import android.os.Bundle;
import android.view.View;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.List;

public class MainActivity extends AppCompatActivity {

    private BeerExpert expert = new BeerExpert();
    private StationExpert stationExpert = new StationExpert();


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
    }

    public void onClickFindBeer(View view) {

        Spinner spinner = (Spinner) findViewById(R.id.beer_color);

        String beerType = String.valueOf(spinner.getSelectedItem());

        List<String> brands = expert.getBrands(beerType);

        StringBuilder formattedBrands = new StringBuilder();
        for (String brand : brands) {
            formattedBrands.append(brand).append("\n");
        }

        TextView textView = (TextView) findViewById(R.id.brands);
        textView.setText(formattedBrands);
    }

    public void onClickFindStations(View view){

        Spinner spinner = (Spinner) findViewById(R.id.zone);
        String zone = String.valueOf(spinner.getSelectedItem());

        List<String> stations = stationExpert.getStations(zone);

        StringBuilder formattedStations = new StringBuilder();

        for(String station : stations){
            formattedStations.append(station).append("\n");
        }

        TextView textView = (TextView) findViewById(R.id.stations);
        textView.setText(formattedStations);
    }

}
