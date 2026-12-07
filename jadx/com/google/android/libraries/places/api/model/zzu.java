package com.google.android.libraries.places.api.model;

import androidx.annotation.q0;
import com.google.android.libraries.places.api.model.ContentBlock;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzu extends ContentBlock.Builder {
    private String zza;
    private String zzb;
    private List zzc;
    private List zzd;

    zzu() {
    }

    @Override // com.google.android.libraries.places.api.model.ContentBlock.Builder
    public final ContentBlock.Builder setContent(@q0 String str) {
        this.zza = str;
        return this;
    }

    @Override // com.google.android.libraries.places.api.model.ContentBlock.Builder
    public final ContentBlock.Builder setContentLanguageCode(@q0 String str) {
        this.zzb = str;
        return this;
    }

    @Override // com.google.android.libraries.places.api.model.ContentBlock.Builder
    public final ContentBlock.Builder setReferencedPlaceIds(@q0 List<String> list) {
        this.zzd = list;
        return this;
    }

    @Override // com.google.android.libraries.places.api.model.ContentBlock.Builder
    public final ContentBlock.Builder setReferencedPlaceResourceNames(@q0 List<String> list) {
        this.zzc = list;
        return this;
    }

    @Override // com.google.android.libraries.places.api.model.ContentBlock.Builder
    @q0
    final List zza() {
        return this.zzc;
    }

    @Override // com.google.android.libraries.places.api.model.ContentBlock.Builder
    @q0
    final List zzb() {
        return this.zzd;
    }

    @Override // com.google.android.libraries.places.api.model.ContentBlock.Builder
    final ContentBlock zzc() {
        return new zzdb(this.zza, this.zzb, this.zzc, this.zzd);
    }
}