package com.google.android.libraries.places.api.model;

import androidx.annotation.q0;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.libraries.places.api.model.RoutingParameters;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzbr extends RoutingParameters.Builder {
    private LatLng zza;
    private RoutingParameters.TravelMode zzb;
    private RouteModifiers zzc;
    private RoutingParameters.RoutingPreference zzd;

    zzbr() {
    }

    @Override // com.google.android.libraries.places.api.model.RoutingParameters.Builder
    public final RoutingParameters build() {
        return new zzfb(this.zza, this.zzb, this.zzc, this.zzd);
    }

    @Override // com.google.android.libraries.places.api.model.RoutingParameters.Builder
    @q0
    public final LatLng getOrigin() {
        return this.zza;
    }

    @Override // com.google.android.libraries.places.api.model.RoutingParameters.Builder
    @q0
    public final RouteModifiers getRouteModifiers() {
        return this.zzc;
    }

    @Override // com.google.android.libraries.places.api.model.RoutingParameters.Builder
    @q0
    public final RoutingParameters.RoutingPreference getRoutingPreference() {
        return this.zzd;
    }

    @Override // com.google.android.libraries.places.api.model.RoutingParameters.Builder
    @q0
    public final RoutingParameters.TravelMode getTravelMode() {
        return this.zzb;
    }

    @Override // com.google.android.libraries.places.api.model.RoutingParameters.Builder
    public final RoutingParameters.Builder setOrigin(@q0 LatLng latLng) {
        this.zza = latLng;
        return this;
    }

    @Override // com.google.android.libraries.places.api.model.RoutingParameters.Builder
    public final RoutingParameters.Builder setRouteModifiers(@q0 RouteModifiers routeModifiers) {
        this.zzc = routeModifiers;
        return this;
    }

    @Override // com.google.android.libraries.places.api.model.RoutingParameters.Builder
    public final RoutingParameters.Builder setRoutingPreference(@q0 RoutingParameters.RoutingPreference routingPreference) {
        this.zzd = routingPreference;
        return this;
    }

    @Override // com.google.android.libraries.places.api.model.RoutingParameters.Builder
    public final RoutingParameters.Builder setTravelMode(@q0 RoutingParameters.TravelMode travelMode) {
        this.zzb = travelMode;
        return this;
    }
}