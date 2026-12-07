package com.google.android.libraries.places.internal;

import com.google.android.libraries.places.api.model.Place;
import com.google.common.collect.m6;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzjh {
    private static final m6 zza;

    static {
        m6.b bVar = new m6.b();
        bVar.i(Place.Field.ACCESSIBILITY_OPTIONS, "accessibilityOptions");
        bVar.i(Place.Field.ADDRESS_COMPONENTS, "addressComponents");
        bVar.i(Place.Field.ADR_FORMAT_ADDRESS, "adrFormatAddress");
        bVar.i(Place.Field.ALLOWS_DOGS, "allowsDogs");
        bVar.i(Place.Field.BUSINESS_STATUS, "businessStatus");
        bVar.i(Place.Field.CONSUMER_ALERT, "consumerAlert");
        bVar.i(Place.Field.CURBSIDE_PICKUP, "curbsidePickup");
        bVar.i(Place.Field.CURRENT_OPENING_HOURS, "currentOpeningHours");
        bVar.i(Place.Field.CURRENT_SECONDARY_OPENING_HOURS, "currentSecondaryOpeningHours");
        bVar.i(Place.Field.DELIVERY, "delivery");
        bVar.i(Place.Field.DINE_IN, "dineIn");
        bVar.i(Place.Field.DISPLAY_NAME, "displayName");
        bVar.i(Place.Field.EDITORIAL_SUMMARY, "editorialSummary");
        bVar.i(Place.Field.EV_CHARGE_AMENITY_SUMMARY, "evChargeAmenitySummary");
        bVar.i(Place.Field.EV_CHARGE_OPTIONS, "evChargeOptions");
        bVar.i(Place.Field.FORMATTED_ADDRESS, "formattedAddress");
        bVar.i(Place.Field.FUEL_OPTIONS, "fuelOptions");
        bVar.i(Place.Field.GENERATIVE_SUMMARY, "generativeSummary");
        bVar.i(Place.Field.GOOD_FOR_CHILDREN, "goodForChildren");
        bVar.i(Place.Field.GOOD_FOR_GROUPS, "goodForGroups");
        bVar.i(Place.Field.GOOD_FOR_WATCHING_SPORTS, "goodForWatchingSports");
        bVar.i(Place.Field.GOOGLE_MAPS_URI, "googleMapsUri");
        bVar.i(Place.Field.ICON_BACKGROUND_COLOR, "iconBackgroundColor");
        bVar.i(Place.Field.ICON_MASK_URL, "iconMaskBaseUri");
        bVar.i(Place.Field.ID, "id");
        bVar.i(Place.Field.INTERNATIONAL_PHONE_NUMBER, "internationalPhoneNumber");
        bVar.i(Place.Field.LIVE_MUSIC, "liveMusic");
        bVar.i(Place.Field.LOCATION, "location");
        bVar.i(Place.Field.MENU_FOR_CHILDREN, "menuForChildren");
        bVar.i(Place.Field.NATIONAL_PHONE_NUMBER, "nationalPhoneNumber");
        bVar.i(Place.Field.NEIGHBORHOOD_SUMMARY, "neighborhoodSummary");
        bVar.i(Place.Field.OPENING_HOURS, "regularOpeningHours");
        bVar.i(Place.Field.OUTDOOR_SEATING, "outdoorSeating");
        bVar.i(Place.Field.PARKING_OPTIONS, "parkingOptions");
        bVar.i(Place.Field.PAYMENT_OPTIONS, "paymentOptions");
        bVar.i(Place.Field.PHOTO_METADATAS, "photos");
        bVar.i(Place.Field.PLUS_CODE, "plusCode");
        bVar.i(Place.Field.PRICE_LEVEL, "priceLevel");
        bVar.i(Place.Field.PRICE_RANGE, "priceRange");
        bVar.i(Place.Field.PRIMARY_TYPE, "primaryType");
        bVar.i(Place.Field.PRIMARY_TYPE_DISPLAY_NAME, "primaryTypeDisplayName");
        bVar.i(Place.Field.PURE_SERVICE_AREA_BUSINESS, "pureServiceAreaBusiness");
        bVar.i(Place.Field.RATING, "rating");
        bVar.i(Place.Field.RESERVABLE, "reservable");
        bVar.i(Place.Field.RESOURCE_NAME, "name");
        bVar.i(Place.Field.RESTROOM, "restroom");
        bVar.i(Place.Field.REVIEWS, "reviews");
        bVar.i(Place.Field.REVIEW_SUMMARY, "reviewSummary");
        bVar.i(Place.Field.SECONDARY_OPENING_HOURS, "regularSecondaryOpeningHours");
        bVar.i(Place.Field.SERVES_BEER, "servesBeer");
        bVar.i(Place.Field.SERVES_BREAKFAST, "servesBreakfast");
        bVar.i(Place.Field.SERVES_BRUNCH, "servesBrunch");
        bVar.i(Place.Field.SERVES_COCKTAILS, "servesCocktails");
        bVar.i(Place.Field.SERVES_COFFEE, "servesCoffee");
        bVar.i(Place.Field.SERVES_DESSERT, "servesDessert");
        bVar.i(Place.Field.SERVES_DINNER, "servesDinner");
        bVar.i(Place.Field.SERVES_LUNCH, "servesLunch");
        bVar.i(Place.Field.SERVES_VEGETARIAN_FOOD, "servesVegetarianFood");
        bVar.i(Place.Field.SERVES_WINE, "servesWine");
        bVar.i(Place.Field.SHORT_FORMATTED_ADDRESS, "shortFormattedAddress");
        bVar.i(Place.Field.SUB_DESTINATIONS, "subDestinations");
        bVar.i(Place.Field.TAKEOUT, "takeout");
        bVar.i(Place.Field.TYPES, "types");
        bVar.i(Place.Field.USER_RATING_COUNT, "userRatingCount");
        bVar.i(Place.Field.UTC_OFFSET, "utcOffsetMinutes");
        bVar.i(Place.Field.VIEWPORT, "viewport");
        bVar.i(Place.Field.WEBSITE_URI, "websiteUri");
        zza = bVar.d();
    }

    public static List zza(List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = (String) zza.get((Place.Field) it.next());
            if (str != null) {
                arrayList.add(str);
            }
        }
        return arrayList;
    }
}