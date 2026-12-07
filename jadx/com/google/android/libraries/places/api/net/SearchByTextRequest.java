package com.google.android.libraries.places.api.net;

import androidx.annotation.RecentlyNonNull;
import androidx.annotation.RecentlyNullable;
import androidx.annotation.g0;
import androidx.annotation.q0;
import androidx.annotation.x;
import com.google.android.gms.tasks.CancellationToken;
import com.google.android.libraries.places.api.model.EVSearchOptions;
import com.google.android.libraries.places.api.model.LocationBias;
import com.google.android.libraries.places.api.model.LocationRestriction;
import com.google.android.libraries.places.api.model.Place;
import com.google.android.libraries.places.api.model.RoutingParameters;
import com.google.android.libraries.places.api.model.SearchAlongRouteParameters;
import com.google.android.libraries.places.internal.zzmm;
import com.google.common.base.j0;
import com.google.common.collect.e9;
import com.google.common.collect.k6;
import java.util.ArrayList;
import java.util.List;
import r5.c;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
@c
public abstract class SearchByTextRequest implements zzmm {

    /* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
    @c.a
    public static abstract class Builder {
        @RecentlyNonNull
        public SearchByTextRequest build() {
            setPlaceFields(k6.z(getPlaceFields()));
            setPriceLevels(k6.z(getPriceLevels()));
            Double minRating = getMinRating();
            Double dValueOf = Double.valueOf(5.0d);
            Double dValueOf2 = Double.valueOf(1.0d);
            if (minRating != null) {
                j0.z(minRating.doubleValue() >= 1.0d && minRating.doubleValue() <= 5.0d, "Min rating must not be out of range of %s to %s, but was: %s.", dValueOf2, dValueOf, minRating);
            }
            List<Integer> priceLevels = getPriceLevels();
            if (!priceLevels.isEmpty()) {
                for (Integer num : priceLevels) {
                    j0.z(e9.f(0, 4).i(num), "Price level must not be out of range of %s to %s, but was: %s.", dValueOf2, dValueOf, num);
                }
            }
            return zza();
        }

        @RecentlyNullable
        public abstract CancellationToken getCancellationToken();

        @RecentlyNullable
        public abstract EVSearchOptions getEvSearchOptions();

        @RecentlyNullable
        public abstract String getIncludedType();

        @RecentlyNullable
        public abstract LocationBias getLocationBias();

        @RecentlyNullable
        public abstract LocationRestriction getLocationRestriction();

        @RecentlyNullable
        public abstract Integer getMaxResultCount();

        @RecentlyNullable
        public abstract Double getMinRating();

        @RecentlyNonNull
        public abstract List<Place.Field> getPlaceFields();

        @RecentlyNonNull
        public abstract List<Integer> getPriceLevels();

        @RecentlyNullable
        public abstract RankPreference getRankPreference();

        @RecentlyNonNull
        public abstract String getRegionCode();

        @RecentlyNullable
        public abstract RoutingParameters getRoutingParameters();

        @RecentlyNullable
        public abstract SearchAlongRouteParameters getSearchAlongRouteParameters();

        @RecentlyNonNull
        public abstract String getTextQuery();

        public abstract boolean isOpenNow();

        public abstract boolean isPureServiceAreaBusinessesIncluded();

        public abstract boolean isRoutingSummariesIncluded();

        public abstract boolean isStrictTypeFiltering();

        @RecentlyNonNull
        public abstract Builder setCancellationToken(@q0 CancellationToken cancellationToken);

        @RecentlyNonNull
        public abstract Builder setEvSearchOptions(@q0 EVSearchOptions eVSearchOptions);

        @RecentlyNonNull
        public abstract Builder setIncludedType(@q0 String str);

        @RecentlyNonNull
        public abstract Builder setLocationBias(@q0 LocationBias locationBias);

        @RecentlyNonNull
        public abstract Builder setLocationRestriction(@q0 LocationRestriction locationRestriction);

        @RecentlyNonNull
        public abstract Builder setMaxResultCount(@q0 Integer num);

        @RecentlyNonNull
        public abstract Builder setMinRating(@q0 @x(from = 1.0d, to = 5.0d) Double d10);

        @RecentlyNonNull
        public abstract Builder setOpenNow(boolean z10);

        @RecentlyNonNull
        public abstract Builder setPlaceFields(@RecentlyNonNull List<Place.Field> list);

        @RecentlyNonNull
        public abstract Builder setPriceLevels(@RecentlyNonNull List<Integer> list);

        @RecentlyNonNull
        public abstract Builder setPureServiceAreaBusinessesIncluded(boolean z10);

        @RecentlyNonNull
        public abstract Builder setRankPreference(@q0 RankPreference rankPreference);

        @RecentlyNonNull
        public abstract Builder setRegionCode(@RecentlyNonNull String str);

        @RecentlyNonNull
        public abstract Builder setRoutingParameters(@q0 RoutingParameters routingParameters);

        @RecentlyNonNull
        public abstract Builder setRoutingSummariesIncluded(boolean z10);

        @RecentlyNonNull
        public abstract Builder setSearchAlongRouteParameters(@q0 SearchAlongRouteParameters searchAlongRouteParameters);

        @RecentlyNonNull
        public abstract Builder setStrictTypeFiltering(boolean z10);

        @RecentlyNonNull
        public abstract Builder setTextQuery(@RecentlyNonNull String str);

        abstract SearchByTextRequest zza();
    }

    /* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
    public enum RankPreference {
        DISTANCE,
        RELEVANCE
    }

    @RecentlyNonNull
    public static Builder builder(@RecentlyNonNull String str, @RecentlyNonNull List<Place.Field> list) {
        zzs zzsVar = new zzs();
        zzsVar.setOpenNow(false);
        zzsVar.setPlaceFields(list);
        zzsVar.setPriceLevels(new ArrayList());
        zzsVar.setTextQuery(str);
        zzsVar.setStrictTypeFiltering(false);
        zzsVar.setRoutingSummariesIncluded(false);
        zzsVar.setPureServiceAreaBusinessesIncluded(false);
        return zzsVar;
    }

    @RecentlyNonNull
    public static SearchByTextRequest newInstance(@RecentlyNonNull String str, @RecentlyNonNull List<Place.Field> list) {
        return builder(str, list).build();
    }

    @RecentlyNullable
    public abstract EVSearchOptions getEvSearchOptions();

    @RecentlyNullable
    public abstract String getIncludedType();

    @RecentlyNullable
    public abstract LocationBias getLocationBias();

    @RecentlyNullable
    public abstract LocationRestriction getLocationRestriction();

    @RecentlyNullable
    public abstract Integer getMaxResultCount();

    @RecentlyNullable
    @x(from = 1.0d, to = 5.0d)
    public abstract Double getMinRating();

    @RecentlyNonNull
    public abstract List<Place.Field> getPlaceFields();

    @RecentlyNonNull
    @g0(from = 0, to = 4)
    public abstract List<Integer> getPriceLevels();

    @RecentlyNullable
    public abstract RankPreference getRankPreference();

    @RecentlyNullable
    public abstract String getRegionCode();

    @RecentlyNullable
    public abstract RoutingParameters getRoutingParameters();

    @RecentlyNullable
    public abstract SearchAlongRouteParameters getSearchAlongRouteParameters();

    @RecentlyNonNull
    public abstract String getTextQuery();

    public abstract boolean isOpenNow();

    public abstract boolean isPureServiceAreaBusinessesIncluded();

    public abstract boolean isRoutingSummariesIncluded();

    public abstract boolean isStrictTypeFiltering();

    @RecentlyNonNull
    public abstract Builder zza();
}