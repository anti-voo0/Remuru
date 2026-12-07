package com.google.android.libraries.places.api.model;

import android.net.Uri;
import androidx.annotation.q0;
import com.google.android.libraries.places.api.model.GenerativeSummary;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzah extends GenerativeSummary.Builder {
    private String zza;
    private String zzb;
    private Uri zzc;
    private String zzd;
    private String zze;

    zzah() {
    }

    @Override // com.google.android.libraries.places.api.model.GenerativeSummary.Builder
    public final GenerativeSummary build() {
        return new zzdp(this.zza, this.zzb, this.zzc, this.zzd, this.zze);
    }

    @Override // com.google.android.libraries.places.api.model.GenerativeSummary.Builder
    public final GenerativeSummary.Builder setDisclosureText(@q0 String str) {
        this.zzd = str;
        return this;
    }

    @Override // com.google.android.libraries.places.api.model.GenerativeSummary.Builder
    public final GenerativeSummary.Builder setDisclosureTextLanguageCode(@q0 String str) {
        this.zze = str;
        return this;
    }

    @Override // com.google.android.libraries.places.api.model.GenerativeSummary.Builder
    public final GenerativeSummary.Builder setFlagContentUri(@q0 Uri uri) {
        this.zzc = uri;
        return this;
    }

    @Override // com.google.android.libraries.places.api.model.GenerativeSummary.Builder
    public final GenerativeSummary.Builder setOverview(@q0 String str) {
        this.zza = str;
        return this;
    }

    @Override // com.google.android.libraries.places.api.model.GenerativeSummary.Builder
    public final GenerativeSummary.Builder setOverviewLanguageCode(@q0 String str) {
        this.zzb = str;
        return this;
    }
}