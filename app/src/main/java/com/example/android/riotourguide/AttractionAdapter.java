/*
 * Copyright (C) 2016 The Android Open Source Project
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package com.example.android.riotourguide;

import android.content.Context;
import android.support.v4.content.ContextCompat;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.ArrayList;

/**
 * {@link AttractionAdapter} is an {@link ArrayAdapter} that can provide the layout for each list item
 * based on a data source, which is a list of {@link Attraction} objects.
 */
public class AttractionAdapter extends ArrayAdapter<Attraction>  {

    /** Resource ID for the background color for this list of attractions */
    private int mColorResourceId;

    /**
     * Create a new {@link AttractionAdapter} object.
     *
     * @param context is the current context (i.e. Activity) that the adapter is being created in.
     * @param attractions is the list of {@link Attraction}s to be displayed.
     * @param colorResourceId is the resource ID for the background color for this list of attractions
     */
    public AttractionAdapter(Context context, ArrayList<Attraction> attractions, int colorResourceId) {
        super(context, 0, attractions);
        mColorResourceId = colorResourceId;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        // Check if an existing view is being reused, otherwise inflate the view
        View listItemView = convertView;
        if (listItemView == null) {
            listItemView = LayoutInflater.from(getContext()).inflate(
                    R.layout.list_item, parent, false);
        }

        // Get the {@link Attraction} object located at this position in the list
        Attraction currentAtraction = getItem(position);

        // Find the TextView in the list_item.xml layout with the ID atraction_text_view.
        TextView atractionTextView = (TextView) listItemView.findViewById(R.id.atraction_text_view);
        // Get the Miwok translation from the currentAttraction object and set this text on
        // the Miwok TextView.
        atractionTextView.setText(currentAtraction.getAttractionAddressId());

        // Find the TextView in the list_item.xml layout with the ID default_text_view.
        TextView addressTextView = (TextView) listItemView.findViewById(R.id.address_text_view);
        // Get the attractions address from the currentAttraction object and set this text on
        // the address_text_view TextView.
        addressTextView.setText(currentAtraction.getAttractionId());

        // Find the TextView in the list_item.xml layout with the ID open_hours_text_view.
        TextView openHoursTextView = (TextView) listItemView.findViewById(R.id.open_hours_text_view);
        // Get the opening hours for the attraction from the currentAttraction object and set this text on
        // the open_hours_text_view TextView.
        openHoursTextView.setText(currentAtraction.getmAttractionOpenHoursId());

        // Find the TextView in the list_item.xml layout with the ID phone_text_view.
        TextView phoneTextView = (TextView) listItemView.findViewById(R.id.phone_text_view);
        // Get the attraction phone number from the currentAttraction object and set this text on
        // the phone_text_view TextView.
        phoneTextView.setText(currentAtraction.getAttractionPhoneId());


        // Find the ImageView in the list_item.xml layout with the ID image.
        ImageView imageView = (ImageView) listItemView.findViewById(R.id.image);

            imageView.setImageResource(currentAtraction.getImageResourceId());
            imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);

        // Set the theme color for the list item
        View textContainer = listItemView.findViewById(R.id.text_container);
        // Find the color that the resource ID maps to
        int color = ContextCompat.getColor(getContext(), mColorResourceId);
        // Set the background color of the text container View
        textContainer.setBackgroundColor(color);

        // Return the whole list item layout (containing 1 ImageView and 3 TextViews) so that it can be shown in
        // the ListView.
        return listItemView;
    }
}