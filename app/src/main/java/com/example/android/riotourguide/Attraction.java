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

/**
 * {@link Attraction} represents a Attraction name that the user wants more info on
 * It contains resource IDs for the attraction name, attraction photo, address,
 * phone and opening hours
 */
public class Attraction {

    /** String resource ID for the attraction name */
    private int mMainAttractionId;

    /** String resource ID for the attraction address */
    private int mAttractionAddressId;

    /** String resource ID for the attraction phone number */
    private int mAttractionPhoneId;

    /** String resource ID for the attraction Open Hours */
    private int mAttractionOpenHoursId;

    /** Image resource ID for the attraction */
    private int mImageResourceId;

    /**
     * Create a new Attraction object.
     *
     * @param attractionId is the string resource ID for the attraction name
     * @param attractionAddressId is the string resource Id for the attraction address
     * @param attractionPhoneId is the string resource Id for the attraction phone number
     * @param attractionOpenHoursId is the string resource Id for the Attraction Opening Hours
     * @param imageResourceId is the drawable resource ID for the image associated with the attraction
     */
    public Attraction(int attractionId, int attractionAddressId, int attractionOpenHoursId, int attractionPhoneId,
                      int imageResourceId) {
        mMainAttractionId = attractionId;
        mAttractionAddressId = attractionAddressId;
        mAttractionPhoneId = attractionPhoneId;
        mAttractionOpenHoursId = attractionOpenHoursId;
        mImageResourceId = imageResourceId;
    }

    /**
     * Get the string resource ID for the attraction name.
     */
    public int getAttractionId() {
        return mMainAttractionId;
    }

    /**
     * Get the string resource ID for the attraction phone number.
     */
    public int getAttractionPhoneId() {
        return mAttractionPhoneId;
    }

    /**
     * Get the string resource ID for the attraction opening hours.
     */
    public int getmAttractionOpenHoursId() { return mAttractionOpenHoursId;    }

    /**
     * Get the string resource ID for the attraction address.
     */
    public int getAttractionAddressId() { return mAttractionAddressId;    }

    /**
     * Return the image resource ID of the attraction.
     */
    public int getImageResourceId() {
        return mImageResourceId;
    }

}