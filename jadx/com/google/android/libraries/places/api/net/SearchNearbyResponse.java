package com.google.android.libraries.places.api.net;

import android.annotation.SuppressLint;
import androidx.annotation.RecentlyNonNull;
import androidx.annotation.RecentlyNullable;
import androidx.annotation.q0;
import com.google.android.libraries.places.api.model.Place;
import com.google.android.libraries.places.api.model.RoutingSummary;
import com.google.common.collect.k6;
import java.util.List;
import r5.c;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
@c
public abstract class SearchNearbyResponse {

    /* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
    @c.a
    public static abstract class Builder {
        @RecentlyNonNull
        public abstract SearchNearbyResponse autoBuild();

        @RecentlyNonNull
        @SuppressLint({"AmbiguousGranuleClass"})
        public SearchNearbyResponse build() {
            setPlaces(k6.z(getPlaces()));
            List<RoutingSummary> routingSummaries = getRoutingSummaries();
            if (routingSummaries != null) {
                setRoutingSummaries(k6.z(routingSummaries));
            }
            return autoBuild();
        }

        @RecentlyNonNull
        public abstract List<Place> getPlaces();

        @RecentlyNullable
        public abstract List<RoutingSummary> getRoutingSummaries();

        @RecentlyNonNull
        public abstract Builder setPlaces(@RecentlyNonNull List<Place> list);

        @RecentlyNonNull
        public abstract Builder setRoutingSummaries(@q0 List<RoutingSummary> list);
    }

    @RecentlyNonNull
    public static Builder builder(@RecentlyNonNull List<Place> list) {
        zzy zzyVar = new zzy();
        zzyVar.setPlaces(list);
        return zzyVar;
    }

    @RecentlyNonNull
    public static SearchNearbyResponse newInstance(@RecentlyNonNull List<Place> list) {
        zzy zzyVar = new zzy();
        zzyVar.setPlaces(list);
        return zzyVar.build();
    }

    @RecentlyNonNull
    public abstract List<Place> getPlaces();

    @RecentlyNullable
    public abstract List<RoutingSummary> getRoutingSummaries();
}