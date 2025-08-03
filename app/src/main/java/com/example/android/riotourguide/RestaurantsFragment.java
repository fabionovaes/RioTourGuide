package com.example.android.riotourguide;


import android.os.Bundle;
import android.support.v4.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListView;

import java.util.ArrayList;

/**
 * {@link RestaurantsFragment} that displays a list of colors vocabulary words.
 */
public class RestaurantsFragment extends Fragment {

    public RestaurantsFragment() {
        // Required empty public constructor
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View rootView = inflater.inflate(R.layout.attraction_list, container, false);


        final ArrayList<Attraction> atractions = new ArrayList<Attraction>();
        atractions.add(new Attraction(R.string.adress_artigiano, R.string.restaurant_artigiano,
                R.string.open_hours_artigiano, R.string.phone_restaurant_artigiano, R.drawable.restaurant_artigiano));
        atractions.add(new Attraction(R.string.adress_alessandro, R.string.restaurant_alesssandro,
                R.string.open_hours_alesssandro, R.string.phone_restaurant_alesssandro, R.drawable.restaurant_alessandro));
        atractions.add(new Attraction(R.string.adress_7zero6, R.string.restaurant_7zero6,
                R.string.open_hours_7zero6, R.string.phone_restaurant_7zero6, R.drawable.restaurant_7zero6));
        atractions.add(new Attraction(R.string.adress_paris_gastro, R.string.restaurant_paris_gastro,
                R.string.open_hours_paris_gastro, R.string.phone_restaurant_paris_gastro, R.drawable.restaurant_paris_gastro));
        atractions.add(new Attraction(R.string.adress_sushi_leblon, R.string.restaurant_sushi_leblon,
                R.string.open_hours_sushi_leblon, R.string.phone_restaurant_sushi_leblon, R.drawable.restaurant_sushi_leblon));
        atractions.add(new Attraction(R.string.adress_marius, R.string.restaurant_marius,
                R.string.open_hours_marius, R.string.phone_restaurant_marius, R.drawable.restaurant_marius));

        // Create an {@link AttractionAdapter}, whose data source is a list of {@link Attraction}s. The
        // adapter knows how to create list items for each item in the list.
        AttractionAdapter adapter = new AttractionAdapter(getActivity(), atractions, R.color.category_restaurants);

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
