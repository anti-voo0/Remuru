package com.google.android.libraries.places.api.net;

import androidx.annotation.q0;
import com.google.android.libraries.places.api.model.Place;
import com.google.android.libraries.places.api.model.RoutingSummary;
import com.google.android.libraries.places.api.net.SearchNearbyResponse;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzy extends SearchNearbyResponse.Builder {
    private List zza;
    private List zzb;

    zzy() {
    }

    @Override // com.google.android.libraries.places.api.net.SearchNearbyResponse.Builder
    public final SearchNearbyResponse autoBuild() {
        List list = this.zza;
        if (list != null) {
            return new zzz(list, this.zzb, null);
        }
        throw new IllegalStateException("Missing required properties: places");
    }

    @Override // com.google.android.libraries.places.api.net.SearchNearbyResponse.Builder
    public final List<Place> getPlaces() {
        List<Place> list = this.zza;
        if (list != null) {
            return list;
        }
        throw new IllegalStateException("Property \"places\" has not been set");
    }

    @Override // com.google.android.libraries.places.api.net.SearchNearbyResponse.Builder
    @q0
    public final List<RoutingSummary> getRoutingSummaries() {
        return this.zzb;
    }

    @Override // com.google.android.libraries.places.api.net.SearchNearbyResponse.Builder
    public final SearchNearbyResponse.Builder setPlaces(List<Place> list) {
        if (list == null) {
            throw new NullPointerException("Null places");
        }
        this.zza = list;
        return this;
    }

    @Override // com.google.android.libraries.places.api.net.SearchNearbyResponse.Builder
    public final SearchNearbyResponse.Builder setRoutingSummaries(@q0 List<RoutingSummary> list) {
        this.zzb = list;
        return this;
    }
}