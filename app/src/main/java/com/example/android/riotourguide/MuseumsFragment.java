package com.example.android.riotourguide;


import android.os.Bundle;
import android.support.v4.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListView;
import java.util.ArrayList;

/**
 * {@link MuseumsFragment} that displays a list of museums.
 */
public class MuseumsFragment extends Fragment {

    public MuseumsFragment() {
        // Required empty public constructor
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View rootView = inflater.inflate(R.layout.attraction_list, container, false);

        // Create a list of Museums attraction
        final ArrayList<Attraction> atractions = new ArrayList<Attraction>();
        atractions.add(new Attraction(R.string.museum_of_tomorrow, R.string.attraction_museum_of_tomorrow,
                R.string.open_hours_museum_of_tomorrow, R.string.phone_museum_of_tomorrow, R.drawable.museu_do_amanha));
        atractions.add(new Attraction(R.string.museum_mac, R.string.attraction_mac,
                R.string.open_hours_mac, R.string.phone_mac, R.drawable.mac));
        atractions.add(new Attraction(R.string.museum_of_art, R.string.attraction_museum_of_art,
                R.string.open_hours_museum_of_art, R.string.phone_museum_of_modern_art, R.drawable.museum_of_art));
        atractions.add(new Attraction(R.string.catate_palace, R.string.attraction_catete_palace,
                R.string.open_hours_catete_palace, R.string.phone_catete_palace, R.drawable.catete_palace));
        atractions.add(new Attraction(R.string.museum_or_modern_art, R.string.attraction_museum_of_modern_art,
                R.string.open_hours_museum_of_modern_art, R.string.phone_museum_of_art, R.drawable.museum_of_modern_art));

        // Create an {@link AttractionAdapter}, whose data source is a list of {@link Attraction}s. The
        // adapter knows how to create list items for each item in the list.
        AttractionAdapter adapter = new AttractionAdapter(getActivity(), atractions, R.color.category_museums);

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
