package com.google.android.libraries.places.api.model;

import android.net.Uri;
import androidx.annotation.q0;
import com.google.android.libraries.places.api.model.EvChargeAmenitySummary;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzab extends EvChargeAmenitySummary.Builder {
    private ContentBlock zza;
    private ContentBlock zzb;
    private ContentBlock zzc;
    private ContentBlock zzd;
    private Uri zze;
    private String zzf;
    private String zzg;

    zzab() {
    }

    @Override // com.google.android.libraries.places.api.model.EvChargeAmenitySummary.Builder
    public final EvChargeAmenitySummary build() {
        ContentBlock contentBlock = this.zza;
        if (contentBlock != null) {
            return new zzdj(contentBlock, this.zzb, this.zzc, this.zzd, this.zze, this.zzf, this.zzg);
        }
        throw new IllegalStateException("Missing required properties: overview");
    }

    @Override // com.google.android.libraries.places.api.model.EvChargeAmenitySummary.Builder
    public final EvChargeAmenitySummary.Builder setCoffee(@q0 ContentBlock contentBlock) {
        this.zzb = contentBlock;
        return this;
    }

    @Override // com.google.android.libraries.places.api.model.EvChargeAmenitySummary.Builder
    public final EvChargeAmenitySummary.Builder setDisclosureText(@q0 String str) {
        this.zzf = str;
        return this;
    }

    @Override // com.google.android.libraries.places.api.model.EvChargeAmenitySummary.Builder
    public final EvChargeAmenitySummary.Builder setDisclosureTextLanguageCode(@q0 String str) {
        this.zzg = str;
        return this;
    }

    @Override // com.google.android.libraries.places.api.model.EvChargeAmenitySummary.Builder
    public final EvChargeAmenitySummary.Builder setFlagContentUri(@q0 Uri uri) {
        this.zze = uri;
        return this;
    }

    @Override // com.google.android.libraries.places.api.model.EvChargeAmenitySummary.Builder
    public final EvChargeAmenitySummary.Builder setRestaurant(@q0 ContentBlock contentBlock) {
        this.zzc = contentBlock;
        return this;
    }

    @Override // com.google.android.libraries.places.api.model.EvChargeAmenitySummary.Builder
    public final EvChargeAmenitySummary.Builder setStore(@q0 ContentBlock contentBlock) {
        this.zzd = contentBlock;
        return this;
    }

    final EvChargeAmenitySummary.Builder zza(ContentBlock contentBlock) {
        if (contentBlock == null) {
            throw new NullPointerException("Null overview");
        }
        this.zza = contentBlock;
        return this;
    }
}