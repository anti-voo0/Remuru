package com.google.android.libraries.places.api.model;

import androidx.annotation.q0;
import com.google.android.libraries.places.api.model.AuthorAttribution;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzf extends AuthorAttribution.Builder {
    private String zza;
    private String zzb;
    private String zzc;

    zzf() {
    }

    @Override // com.google.android.libraries.places.api.model.AuthorAttribution.Builder
    @q0
    public final String getPhotoUri() {
        return this.zzc;
    }

    @Override // com.google.android.libraries.places.api.model.AuthorAttribution.Builder
    @q0
    public final String getUri() {
        return this.zzb;
    }

    @Override // com.google.android.libraries.places.api.model.AuthorAttribution.Builder
    public final AuthorAttribution.Builder setPhotoUri(@q0 String str) {
        this.zzc = str;
        return this;
    }

    @Override // com.google.android.libraries.places.api.model.AuthorAttribution.Builder
    public final AuthorAttribution.Builder setUri(@q0 String str) {
        this.zzb = str;
        return this;
    }

    final AuthorAttribution.Builder zza(String str) {
        if (str == null) {
            throw new NullPointerException("Null name");
        }
        this.zza = str;
        return this;
    }

    @Override // com.google.android.libraries.places.api.model.AuthorAttribution.Builder
    final AuthorAttribution zzb() {
        String str = this.zza;
        if (str != null) {
            return new zzcj(str, this.zzb, this.zzc);
        }
        throw new IllegalStateException("Missing required properties: name");
    }
}