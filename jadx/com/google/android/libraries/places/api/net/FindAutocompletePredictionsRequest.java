package com.google.android.libraries.places.api.net;

import androidx.annotation.RecentlyNonNull;
import androidx.annotation.RecentlyNullable;
import androidx.annotation.q0;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.tasks.CancellationToken;
import com.google.android.libraries.places.api.model.AutocompleteSessionToken;
import com.google.android.libraries.places.api.model.LocationBias;
import com.google.android.libraries.places.api.model.LocationRestriction;
import com.google.android.libraries.places.internal.zzmm;
import com.google.common.collect.k6;
import java.util.ArrayList;
import java.util.List;
import r5.c;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
@c
public abstract class FindAutocompletePredictionsRequest implements zzmm {

    /* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
    @c.a
    public static abstract class Builder {
        @RecentlyNonNull
        public FindAutocompletePredictionsRequest build() {
            setCountries(k6.z(getCountries()));
            setTypesFilter(k6.z(getTypesFilter()));
            return zza();
        }

        @RecentlyNullable
        public abstract CancellationToken getCancellationToken();

        @RecentlyNonNull
        public abstract List<String> getCountries();

        @RecentlyNullable
        public abstract Integer getInputOffset();

        @RecentlyNullable
        public abstract LocationBias getLocationBias();

        @RecentlyNullable
        public abstract LocationRestriction getLocationRestriction();

        @RecentlyNullable
        public abstract LatLng getOrigin();

        @RecentlyNullable
        public abstract String getQuery();

        @RecentlyNullable
        public abstract String getRegionCode();

        @RecentlyNullable
        public abstract AutocompleteSessionToken getSessionToken();

        @RecentlyNonNull
        public abstract List<String> getTypesFilter();

        public abstract boolean isPureServiceAreaBusinessesIncluded();

        @RecentlyNonNull
        public abstract Builder setCancellationToken(@q0 CancellationToken cancellationToken);

        @RecentlyNonNull
        public abstract Builder setCountries(@RecentlyNonNull List<String> list);

        @RecentlyNonNull
        public Builder setCountries(@RecentlyNonNull String... strArr) {
            return setCountries(k6.E(strArr));
        }

        @RecentlyNonNull
        public abstract Builder setInputOffset(@q0 Integer num);

        @RecentlyNonNull
        public abstract Builder setLocationBias(@q0 LocationBias locationBias);

        @RecentlyNonNull
        public abstract Builder setLocationRestriction(@q0 LocationRestriction locationRestriction);

        @RecentlyNonNull
        public abstract Builder setOrigin(@q0 LatLng latLng);

        @RecentlyNonNull
        public abstract Builder setPureServiceAreaBusinessesIncluded(boolean z10);

        @RecentlyNonNull
        public abstract Builder setQuery(@q0 String str);

        @RecentlyNonNull
        public abstract Builder setRegionCode(@q0 String str);

        @RecentlyNonNull
        public abstract Builder setSessionToken(@q0 AutocompleteSessionToken autocompleteSessionToken);

        @RecentlyNonNull
        public abstract Builder setTypesFilter(@RecentlyNonNull List<String> list);

        abstract FindAutocompletePredictionsRequest zza();
    }

    @RecentlyNonNull
    public static Builder builder() {
        zzj zzjVar = new zzj();
        zzjVar.setCountries(new ArrayList());
        zzjVar.setTypesFilter(new ArrayList());
        zzjVar.setPureServiceAreaBusinessesIncluded(false);
        return zzjVar;
    }

    @RecentlyNonNull
    public static FindAutocompletePredictionsRequest newInstance(@q0 String str) {
        Builder builder = builder();
        builder.setQuery(str);
        return builder.build();
    }

    @Override // com.google.android.libraries.places.internal.zzmm
    @RecentlyNullable
    public abstract CancellationToken getCancellationToken();

    @RecentlyNonNull
    public abstract List<String> getCountries();

    @RecentlyNullable
    public abstract Integer getInputOffset();

    @RecentlyNullable
    public abstract LocationBias getLocationBias();

    @RecentlyNullable
    public abstract LocationRestriction getLocationRestriction();

    @RecentlyNullable
    public abstract LatLng getOrigin();

    @RecentlyNullable
    public abstract String getQuery();

    @RecentlyNullable
    public abstract String getRegionCode();

    @RecentlyNullable
    public abstract AutocompleteSessionToken getSessionToken();

    @RecentlyNonNull
    public abstract List<String> getTypesFilter();

    public abstract boolean isPureServiceAreaBusinessesIncluded();
}