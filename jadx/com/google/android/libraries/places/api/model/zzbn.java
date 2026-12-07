package com.google.android.libraries.places.api.model;

import android.net.Uri;
import androidx.annotation.q0;
import com.google.android.libraries.places.api.model.ReviewSummary;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzbn extends ReviewSummary.Builder {
    private String zza;
    private String zzb;
    private Uri zzc;
    private String zzd;
    private String zze;
    private Uri zzf;

    zzbn() {
    }

    @Override // com.google.android.libraries.places.api.model.ReviewSummary.Builder
    public final ReviewSummary build() {
        return new zzex(this.zza, this.zzb, this.zzc, this.zzd, this.zze, this.zzf);
    }

    @Override // com.google.android.libraries.places.api.model.ReviewSummary.Builder
    public final ReviewSummary.Builder setDisclosureText(@q0 String str) {
        this.zzd = str;
        return this;
    }

    @Override // com.google.android.libraries.places.api.model.ReviewSummary.Builder
    public final ReviewSummary.Builder setDisclosureTextLanguageCode(@q0 String str) {
        this.zze = str;
        return this;
    }

    @Override // com.google.android.libraries.places.api.model.ReviewSummary.Builder
    public final ReviewSummary.Builder setFlagContentUri(@q0 Uri uri) {
        this.zzc = uri;
        return this;
    }

    @Override // com.google.android.libraries.places.api.model.ReviewSummary.Builder
    public final ReviewSummary.Builder setReviewsUri(@q0 Uri uri) {
        this.zzf = uri;
        return this;
    }

    @Override // com.google.android.libraries.places.api.model.ReviewSummary.Builder
    public final ReviewSummary.Builder setText(@q0 String str) {
        this.zza = str;
        return this;
    }

    @Override // com.google.android.libraries.places.api.model.ReviewSummary.Builder
    public final ReviewSummary.Builder setTextLanguageCode(@q0 String str) {
        this.zzb = str;
        return this;
    }
}