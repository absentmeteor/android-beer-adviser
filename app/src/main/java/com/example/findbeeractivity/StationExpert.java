package com.example.findbeeractivity;

import java.util.ArrayList;
import java.util.List;

public class StationExpert {

    public List<String> getStations(String zone){

        List<String> stations = new ArrayList<>();

        if(zone.equals("Caribe")){
            stations.add("Terpel Barranquilla");
            stations.add("Primax Cartagena");
        }
        else if(zone.equals("Andina")){
            stations.add("Terpel Bogotá");
            stations.add("Primax Medellín");
        }
        else{
            stations.add("Estación Regional ");
        }

        return stations;
    }
}
