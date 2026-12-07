package com.google.android.libraries.places.internal;

import com.google.android.gms.maps.model.LatLng;
import com.google.android.libraries.places.api.model.RouteModifiers;
import com.google.android.libraries.places.api.model.RoutingParameters;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzju {
    zzju(zzhm zzhmVar) {
    }

    public static final zzbau zza(RoutingParameters routingParameters) {
        zzbat zzbatVarZza = zzbau.zza();
        LatLng origin = routingParameters.getOrigin();
        if (origin != null) {
            zzbatVarZza.zza(zzhm.zza(origin));
        }
        RoutingParameters.TravelMode travelMode = routingParameters.getTravelMode();
        int i10 = 5;
        if (travelMode != null) {
            RoutingParameters.RoutingPreference routingPreference = RoutingParameters.RoutingPreference.ROUTING_PREFERENCE_UNSPECIFIED;
            int iOrdinal = travelMode.ordinal();
            zzbatVarZza.zzc(iOrdinal != 1 ? iOrdinal != 2 ? iOrdinal != 3 ? iOrdinal != 4 ? 2 : 6 : 5 : 4 : 3);
        }
        RouteModifiers routeModifiers = routingParameters.getRouteModifiers();
        if (routeModifiers != null) {
            zzbar zzbarVarZza = zzbas.zza();
            zzbarVarZza.zza(routeModifiers.isTollAvoided());
            zzbarVarZza.zzb(routeModifiers.isHighwayAvoided());
            zzbarVarZza.zzc(routeModifiers.isFerryAvoided());
            zzbarVarZza.zzd(routeModifiers.isIndoorAvoided());
            zzbatVarZza.zzb((zzbas) zzbarVarZza.zzG());
        }
        RoutingParameters.RoutingPreference routingPreference2 = routingParameters.getRoutingPreference();
        if (routingPreference2 != null) {
            RoutingParameters.TravelMode travelMode2 = RoutingParameters.TravelMode.TRAVEL_MODE_UNSPECIFIED;
            int iOrdinal2 = routingPreference2.ordinal();
            if (iOrdinal2 == 1) {
                i10 = 3;
            } else if (iOrdinal2 == 2) {
                i10 = 4;
            } else if (iOrdinal2 != 3) {
                i10 = 2;
            }
            zzbatVarZza.zzd(i10);
        }
        return (zzbau) zzbatVarZza.zzG();
    }
}