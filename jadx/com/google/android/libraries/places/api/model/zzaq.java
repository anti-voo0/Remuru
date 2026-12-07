package com.google.android.libraries.places.api.model;

import android.net.Uri;
import androidx.annotation.q0;
import com.google.android.libraries.places.api.model.NeighborhoodSummary;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzaq extends NeighborhoodSummary.Builder {
    private ContentBlock zza;
    private ContentBlock zzb;
    private Uri zzc;
    private String zzd;
    private String zze;

    zzaq() {
    }

    @Override // com.google.android.libraries.places.api.model.NeighborhoodSummary.Builder
    public final NeighborhoodSummary build() {
        return new zzdz(this.zza, this.zzb, this.zzc, this.zzd, this.zze);
    }

    @Override // com.google.android.libraries.places.api.model.NeighborhoodSummary.Builder
    public final NeighborhoodSummary.Builder setDescription(@q0 ContentBlock contentBlock) {
        this.zzb = contentBlock;
        return this;
    }

    @Override // com.google.android.libraries.places.api.model.NeighborhoodSummary.Builder
    public final NeighborhoodSummary.Builder setDisclosureText(@q0 String str) {
        this.zzd = str;
        return this;
    }

    @Override // com.google.android.libraries.places.api.model.NeighborhoodSummary.Builder
    public final NeighborhoodSummary.Builder setDisclosureTextLanguageCode(@q0 String str) {
        this.zze = str;
        return this;
    }

    @Override // com.google.android.libraries.places.api.model.NeighborhoodSummary.Builder
    public final NeighborhoodSummary.Builder setFlagContentUri(@q0 Uri uri) {
        this.zzc = uri;
        return this;
    }

    @Override // com.google.android.libraries.places.api.model.NeighborhoodSummary.Builder
    public final NeighborhoodSummary.Builder setOverview(@q0 ContentBlock contentBlock) {
        this.zza = contentBlock;
        return this;
    }
}