package com.google.android.libraries.places.api.model;

import android.os.Parcelable;
import androidx.annotation.RecentlyNonNull;
import com.google.common.collect.k6;
import java.util.List;
import r5.c;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
@c
public abstract class FuelOptions implements Parcelable {

    /* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
    @c.a
    public static abstract class Builder {
        @RecentlyNonNull
        public FuelOptions build() {
            setFuelPrices(k6.z(getFuelPrices()));
            return zza();
        }

        @RecentlyNonNull
        public abstract List<FuelPrice> getFuelPrices();

        @RecentlyNonNull
        public abstract Builder setFuelPrices(@RecentlyNonNull List<FuelPrice> list);

        abstract FuelOptions zza();
    }

    @RecentlyNonNull
    public static FuelOptions newInstance(@RecentlyNonNull List<FuelPrice> list) {
        zzad zzadVar = new zzad();
        zzadVar.setFuelPrices(list);
        return zzadVar.build();
    }

    @RecentlyNonNull
    public abstract List<FuelPrice> getFuelPrices();
}