package com.example.android.riotourguide;


import android.os.Bundle;
import android.support.v4.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListView;

import java.util.ArrayList;

/**
 * {@link BarsFragment} that displays a list of bars choices.
 */
public class BarsFragment extends Fragment {


    public BarsFragment() {
        // Required empty public constructor
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View rootView = inflater.inflate(R.layout.attraction_list, container, false);


        // Create a list of attractions
        final ArrayList<Attraction> attractions = new ArrayList<Attraction>();
        attractions.add(new Attraction(R.string.adddress_viasete,
                R.string.viasete, R.string.open_hours_viasete, R.string.phone_viasete, R.drawable.bar_viasete));
        attractions.add(new Attraction(R.string.adddress_bar_urca,
                R.string.barurca, R.string.open_hours_barurca, R.string.phone_barurca, R.drawable.bar_urca));
        attractions.add(new Attraction(R.string.adddress_delirium,
                R.string.delirium, R.string.open_hours_delirium, R.string.phone_delirium, R.drawable.bar_delirium));
        attractions.add(new Attraction(R.string.adddress_pubescondido,
                R.string.pubescondido, R.string.open_hours_pubescondido, R.string.phone_pubescondido, R.drawable.bar_pubescondido));
        attractions.add(new Attraction(R.string.adddress_belmonteleblon,
                R.string.botecobelmonte, R.string.open_hours_botecobelmonte, R.string.phone_botecobelmonte, R.drawable.bar_belmonteleblon));

        // Create an {@link AttractionAdapter}, whose data source is a list of {@link Attraction}s. The
        // adapter knows how to create list items for each item in the list.
        AttractionAdapter adapter = new AttractionAdapter(getActivity(), attractions, R.color.category_bars);


        // Find the {@link ListView} object in the view hierarchy of the {@link Activity}.
        // There should be a {@link ListView} with the view ID called list, which is declared in the
        // attraction_list.xml layout file.
        ListView listView = (ListView) rootView.findViewById(R.id.list);

        // Make the {@link ListView} use the {@link AtractionAdapter} we created above, so that the
        // {@link ListView} will display list items for each {@link Attraction} in the list.
        listView.setAdapter(adapter);

        return rootView;
    }

    }
