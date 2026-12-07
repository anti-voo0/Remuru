package com.google.android.libraries.places.api.model;

import androidx.annotation.q0;
import com.google.android.libraries.places.api.model.EVSearchOptions;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzy extends EVSearchOptions.Builder {
    private Double zza;
    private List zzb;

    zzy() {
    }

    @Override // com.google.android.libraries.places.api.model.EVSearchOptions.Builder
    public final EVSearchOptions build() {
        return new zzdf(this.zza, this.zzb);
    }

    @Override // com.google.android.libraries.places.api.model.EVSearchOptions.Builder
    @q0
    public final List<EVConnectorType> getConnectorTypes() {
        return this.zzb;
    }

    @Override // com.google.android.libraries.places.api.model.EVSearchOptions.Builder
    @q0
    public final Double getMinimumChargingRateKw() {
        return this.zza;
    }

    @Override // com.google.android.libraries.places.api.model.EVSearchOptions.Builder
    public final EVSearchOptions.Builder setConnectorTypes(@q0 List<EVConnectorType> list) {
        this.zzb = list;
        return this;
    }

    @Override // com.google.android.libraries.places.api.model.EVSearchOptions.Builder
    public final EVSearchOptions.Builder setMinimumChargingRateKw(@q0 Double d10) {
        this.zza = d10;
        return this;
    }
}