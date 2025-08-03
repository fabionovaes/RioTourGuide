package com.example.android.riotourguide;


import android.os.Bundle;
import android.support.v4.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListView;

import java.util.ArrayList;

/**
 * {@link SightFragment} that displays a list sights.
 */
public class SightFragment extends Fragment {

    public SightFragment() {
        // Required empty public constructor
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View rootView = inflater.inflate(R.layout.attraction_list, container, false);

        // Create a list of sights
        final ArrayList<Attraction> attractions = new ArrayList<Attraction>();
        attractions.add(new Attraction(R.string.adress_christ, R.string.christ_the_redeemer,
                R.string.open_hours_christ_the_redeemer, R.string.phone_christ_the_redeemer, R.drawable.christ_the_redeemer));
        attractions.add(new Attraction(R.string.adress_jardim_botanico, R.string.jardim_botanico,
                R.string.open_hours_jardim_botanico, R.string.phone_jardim_botanico, R.drawable.jardim_botanico));
        attractions.add(new Attraction(R.string.adress_sugar_loaf, R.string.sugar_loaf,
                R.string.open_hours_sugar_loaf, R.string.phone_sugar_loaf, R.drawable.sugar_loaf));
        attractions.add(new Attraction(R.string.address_ipanema_beach, R.string.ipanema_beach,
                R.string.open_hours_ipanema_beach, R.string.phone_ipanema_beach, R.drawable.ipanema_beach));
        attractions.add(new Attraction(R.string.address_parque_lage, R.string.parque_lage,
                R.string.open_hours_parque_lage, R.string.phone_parque_lage, R.drawable.parque_lage));
        attractions.add(new Attraction(R.string.address_forte_de_copacabana, R.string.forte_de_copacabana,
                R.string.open_hours_forte_de_copacabana, R.string.phone_forte_de_copacabana, R.drawable.forte_copacabana));

        // Create an {@link AttractionAdapter}, whose data source is a list of {@link Attraction}s. The
        // adapter knows how to create list items for each item in the list.
        AttractionAdapter adapter = new AttractionAdapter(getActivity(), attractions, R.color.category_sights);

        // Find the {@link ListView} object in the view hierarchy of the {@link Activity}.
        // There should be a {@link ListView} with the view ID called list, which is declared in the
        // attraction_list.xml layout file.
        ListView listView = (ListView) rootView.findViewById(R.id.list);

        // Make the {@link ListView} use the {@link AttractionAdapter} we created above, so that the
        // {@link ListView} will display list items for each {@link Attraction} in the list.
        listView.setAdapter(adapter);

        return rootView;
    }
    }