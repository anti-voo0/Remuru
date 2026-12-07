package com.google.android.libraries.places.api.model;

import android.os.Parcelable;
import androidx.annotation.RecentlyNonNull;
import com.google.android.libraries.places.api.model.Place;
import r5.c;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
@c
public abstract class ParkingOptions implements Parcelable {

    /* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
    @c.a
    public static abstract class Builder {
        @RecentlyNonNull
        public abstract ParkingOptions build();

        @RecentlyNonNull
        public abstract Place.BooleanPlaceAttributeValue getFreeGarageParking();

        @RecentlyNonNull
        public abstract Place.BooleanPlaceAttributeValue getFreeParkingLot();

        @RecentlyNonNull
        public abstract Place.BooleanPlaceAttributeValue getFreeStreetParking();

        @RecentlyNonNull
        public abstract Place.BooleanPlaceAttributeValue getPaidGarageParking();

        @RecentlyNonNull
        public abstract Place.BooleanPlaceAttributeValue getPaidParkingLot();

        @RecentlyNonNull
        public abstract Place.BooleanPlaceAttributeValue getPaidStreetParking();

        @RecentlyNonNull
        public abstract Place.BooleanPlaceAttributeValue getValetParking();

        @RecentlyNonNull
        public abstract Builder setFreeGarageParking(@RecentlyNonNull Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue);

        @RecentlyNonNull
        public abstract Builder setFreeParkingLot(@RecentlyNonNull Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue);

        @RecentlyNonNull
        public abstract Builder setFreeStreetParking(@RecentlyNonNull Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue);

        @RecentlyNonNull
        public abstract Builder setPaidGarageParking(@RecentlyNonNull Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue);

        @RecentlyNonNull
        public abstract Builder setPaidParkingLot(@RecentlyNonNull Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue);

        @RecentlyNonNull
        public abstract Builder setPaidStreetParking(@RecentlyNonNull Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue);

        @RecentlyNonNull
        public abstract Builder setValetParking(@RecentlyNonNull Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue);
    }

    @RecentlyNonNull
    public static Builder builder() {
        zzau zzauVar = new zzau();
        Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue = Place.BooleanPlaceAttributeValue.UNKNOWN;
        zzauVar.setFreeParkingLot(booleanPlaceAttributeValue);
        zzauVar.setPaidParkingLot(booleanPlaceAttributeValue);
        zzauVar.setFreeStreetParking(booleanPlaceAttributeValue);
        zzauVar.setPaidStreetParking(booleanPlaceAttributeValue);
        zzauVar.setValetParking(booleanPlaceAttributeValue);
        zzauVar.setFreeGarageParking(booleanPlaceAttributeValue);
        zzauVar.setPaidGarageParking(booleanPlaceAttributeValue);
        return zzauVar;
    }

    @RecentlyNonNull
    public abstract Place.BooleanPlaceAttributeValue getFreeGarageParking();

    @RecentlyNonNull
    public abstract Place.BooleanPlaceAttributeValue getFreeParkingLot();

    @RecentlyNonNull
    public abstract Place.BooleanPlaceAttributeValue getFreeStreetParking();

    @RecentlyNonNull
    public abstract Place.BooleanPlaceAttributeValue getPaidGarageParking();

    @RecentlyNonNull
    public abstract Place.BooleanPlaceAttributeValue getPaidParkingLot();

    @RecentlyNonNull
    public abstract Place.BooleanPlaceAttributeValue getPaidStreetParking();

    @RecentlyNonNull
    public abstract Place.BooleanPlaceAttributeValue getValetParking();
}