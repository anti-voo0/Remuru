package com.google.android.libraries.places.api.model;

import androidx.fragment.app.v0;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
abstract class zzae extends FuelOptions {
    private final List zza;

    zzae(List list) {
        if (list == null) {
            throw new NullPointerException("Null fuelPrices");
        }
        this.zza = list;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof FuelOptions) {
            return this.zza.equals(((FuelOptions) obj).getFuelPrices());
        }
        return false;
    }

    @Override // com.google.android.libraries.places.api.model.FuelOptions
    public final List<FuelPrice> getFuelPrices() {
        return this.zza;
    }

    public final int hashCode() {
        return this.zza.hashCode() ^ 1000003;
    }

    public final String toString() {
        String string = this.zza.toString();
        return v0.a(new StringBuilder(string.length() + 24), "FuelOptions{fuelPrices=", string, "}");
    }
}