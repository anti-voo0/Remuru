package com.google.android.libraries.places.internal;

import android.text.TextUtils;
import com.google.android.libraries.places.api.model.Place;
import com.google.common.collect.m6;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzls {
    private static final m6 zza;

    static {
        m6.b bVar = new m6.b();
        bVar.i(Place.Field.ADDRESS_COMPONENTS, "address_components");
        bVar.i(Place.Field.BUSINESS_STATUS, "business_status");
        bVar.i(Place.Field.CURBSIDE_PICKUP, "curbside_pickup");
        bVar.i(Place.Field.CURRENT_OPENING_HOURS, "current_opening_hours");
        bVar.i(Place.Field.DELIVERY, "delivery");
        bVar.i(Place.Field.DINE_IN, "dine_in");
        bVar.i(Place.Field.DISPLAY_NAME, "name");
        bVar.i(Place.Field.EDITORIAL_SUMMARY, "editorial_summary");
        bVar.i(Place.Field.FORMATTED_ADDRESS, "formatted_address");
        bVar.i(Place.Field.ICON_BACKGROUND_COLOR, "icon_background_color");
        bVar.i(Place.Field.ICON_MASK_URL, "icon_mask_base_uri");
        bVar.i(Place.Field.ID, "place_id");
        bVar.i(Place.Field.INTERNATIONAL_PHONE_NUMBER, "international_phone_number");
        bVar.i(Place.Field.LOCATION, "geometry/location");
        bVar.i(Place.Field.OPENING_HOURS, "opening_hours");
        bVar.i(Place.Field.PHOTO_METADATAS, "photos");
        bVar.i(Place.Field.PLUS_CODE, "plus_code");
        bVar.i(Place.Field.PRICE_LEVEL, "price_level");
        bVar.i(Place.Field.RATING, "rating");
        bVar.i(Place.Field.RESERVABLE, "reservable");
        bVar.i(Place.Field.SECONDARY_OPENING_HOURS, "secondary_opening_hours");
        bVar.i(Place.Field.SERVES_BEER, "serves_beer");
        bVar.i(Place.Field.SERVES_BREAKFAST, "serves_breakfast");
        bVar.i(Place.Field.SERVES_BRUNCH, "serves_brunch");
        bVar.i(Place.Field.SERVES_DINNER, "serves_dinner");
        bVar.i(Place.Field.SERVES_LUNCH, "serves_lunch");
        bVar.i(Place.Field.SERVES_VEGETARIAN_FOOD, "serves_vegetarian_food");
        bVar.i(Place.Field.SERVES_WINE, "serves_wine");
        bVar.i(Place.Field.TAKEOUT, "takeout");
        bVar.i(Place.Field.TYPES, "types");
        bVar.i(Place.Field.USER_RATING_COUNT, "user_ratings_total");
        bVar.i(Place.Field.UTC_OFFSET, "utc_offset");
        bVar.i(Place.Field.VIEWPORT, "geometry/viewport");
        bVar.i(Place.Field.WEBSITE_URI, "website");
        zza = bVar.d();
    }

    public static List zza(List list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = (String) zza.get((Place.Field) it.next());
            if (str != null) {
                arrayList.add(str);
            }
        }
        return arrayList;
    }

    public static String zzb(List list) {
        StringBuilder sb2 = new StringBuilder();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = (String) zza.get((Place.Field) it.next());
            if (!TextUtils.isEmpty(str)) {
                if (sb2.length() > 0) {
                    sb2.append(",");
                }
                sb2.append(str);
            }
        }
        return sb2.toString();
    }
}