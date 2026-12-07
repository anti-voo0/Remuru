package com.google.android.libraries.places.api.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.q0;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.libraries.places.api.model.RoutingParameters;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzfb extends zzbs {
    public static final Parcelable.Creator<zzfb> CREATOR = new zzfa();

    zzfb(@q0 LatLng latLng, @q0 RoutingParameters.TravelMode travelMode, @q0 RouteModifiers routeModifiers, @q0 RoutingParameters.RoutingPreference routingPreference) {
        super(latLng, travelMode, routeModifiers, routingPreference);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeParcelable(getOrigin(), i10);
        parcel.writeParcelable(getTravelMode(), i10);
        parcel.writeParcelable(getRouteModifiers(), i10);
        parcel.writeParcelable(getRoutingPreference(), i10);
    }
}