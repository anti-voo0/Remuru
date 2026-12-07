package com.google.android.libraries.places.api.model;

import android.os.Parcelable;
import androidx.annotation.RecentlyNonNull;
import com.google.android.libraries.places.api.model.Place;
import r5.c;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
@c
public abstract class PaymentOptions implements Parcelable {

    /* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
    @c.a
    public static abstract class Builder {
        @RecentlyNonNull
        public abstract PaymentOptions build();

        @RecentlyNonNull
        public abstract Place.BooleanPlaceAttributeValue getAcceptsCashOnly();

        @RecentlyNonNull
        public abstract Place.BooleanPlaceAttributeValue getAcceptsCreditCards();

        @RecentlyNonNull
        public abstract Place.BooleanPlaceAttributeValue getAcceptsDebitCards();

        @RecentlyNonNull
        public abstract Place.BooleanPlaceAttributeValue getAcceptsNfc();

        @RecentlyNonNull
        public abstract Builder setAcceptsCashOnly(@RecentlyNonNull Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue);

        @RecentlyNonNull
        public abstract Builder setAcceptsCreditCards(@RecentlyNonNull Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue);

        @RecentlyNonNull
        public abstract Builder setAcceptsDebitCards(@RecentlyNonNull Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue);

        @RecentlyNonNull
        public abstract Builder setAcceptsNfc(@RecentlyNonNull Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue);
    }

    @RecentlyNonNull
    public static Builder builder() {
        zzaw zzawVar = new zzaw();
        Place.BooleanPlaceAttributeValue booleanPlaceAttributeValue = Place.BooleanPlaceAttributeValue.UNKNOWN;
        zzawVar.setAcceptsCreditCards(booleanPlaceAttributeValue);
        zzawVar.setAcceptsDebitCards(booleanPlaceAttributeValue);
        zzawVar.setAcceptsCashOnly(booleanPlaceAttributeValue);
        zzawVar.setAcceptsNfc(booleanPlaceAttributeValue);
        return zzawVar;
    }

    @RecentlyNonNull
    public abstract Place.BooleanPlaceAttributeValue getAcceptsCashOnly();

    @RecentlyNonNull
    public abstract Place.BooleanPlaceAttributeValue getAcceptsCreditCards();

    @RecentlyNonNull
    public abstract Place.BooleanPlaceAttributeValue getAcceptsDebitCards();

    @RecentlyNonNull
    public abstract Place.BooleanPlaceAttributeValue getAcceptsNfc();
}