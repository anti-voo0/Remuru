package com.google.android.libraries.places.api.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.RecentlyNonNull;
import androidx.annotation.RecentlyNullable;
import androidx.annotation.q0;
import com.google.android.gms.maps.model.LatLng;
import r5.c;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
@c
public abstract class RoutingParameters implements Parcelable {

    /* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
    @c.a
    public static abstract class Builder {
        @RecentlyNonNull
        public abstract RoutingParameters build();

        @RecentlyNullable
        public abstract LatLng getOrigin();

        @RecentlyNullable
        public abstract RouteModifiers getRouteModifiers();

        @RecentlyNullable
        public abstract RoutingPreference getRoutingPreference();

        @RecentlyNullable
        public abstract TravelMode getTravelMode();

        @RecentlyNonNull
        public abstract Builder setOrigin(@q0 LatLng latLng);

        @RecentlyNonNull
        public abstract Builder setRouteModifiers(@q0 RouteModifiers routeModifiers);

        @RecentlyNonNull
        public abstract Builder setRoutingPreference(@q0 RoutingPreference routingPreference);

        @RecentlyNonNull
        public abstract Builder setTravelMode(@q0 TravelMode travelMode);
    }

    /* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
    public enum RoutingPreference implements Parcelable {
        ROUTING_PREFERENCE_UNSPECIFIED,
        TRAFFIC_UNAWARE,
        TRAFFIC_AWARE,
        TRAFFIC_AWARE_OPTIMAL;


        @RecentlyNonNull
        public static final Parcelable.Creator<RoutingPreference> CREATOR = new zzgc();

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(@RecentlyNonNull Parcel parcel, int i10) {
            parcel.writeString(name());
        }
    }

    /* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
    public enum TravelMode implements Parcelable {
        TRAVEL_MODE_UNSPECIFIED,
        DRIVE,
        BICYCLE,
        WALK,
        TWO_WHEELER;


        @RecentlyNonNull
        public static final Parcelable.Creator<TravelMode> CREATOR = new zzgd();

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(@RecentlyNonNull Parcel parcel, int i10) {
            parcel.writeString(name());
        }
    }

    @RecentlyNonNull
    public static Builder builder() {
        return new zzbr();
    }

    @RecentlyNullable
    public abstract LatLng getOrigin();

    @RecentlyNullable
    public abstract RouteModifiers getRouteModifiers();

    @RecentlyNullable
    public abstract RoutingPreference getRoutingPreference();

    @RecentlyNullable
    public abstract TravelMode getTravelMode();
}