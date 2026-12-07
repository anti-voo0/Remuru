package com.google.android.libraries.places.api.model;

import android.net.Uri;
import androidx.annotation.q0;
import com.google.android.libraries.places.api.model.ConsumerAlertDetails;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzs extends ConsumerAlertDetails.Builder {
    private String zza;
    private String zzb;
    private String zzc;
    private Uri zzd;

    zzs() {
    }

    @Override // com.google.android.libraries.places.api.model.ConsumerAlertDetails.Builder
    public final ConsumerAlertDetails build() {
        return new zzcz(this.zza, this.zzb, this.zzc, this.zzd);
    }

    @Override // com.google.android.libraries.places.api.model.ConsumerAlertDetails.Builder
    public final ConsumerAlertDetails.Builder setAboutLinkTitle(@q0 String str) {
        this.zzc = str;
        return this;
    }

    @Override // com.google.android.libraries.places.api.model.ConsumerAlertDetails.Builder
    public final ConsumerAlertDetails.Builder setAboutLinkUri(@q0 Uri uri) {
        this.zzd = uri;
        return this;
    }

    @Override // com.google.android.libraries.places.api.model.ConsumerAlertDetails.Builder
    public final ConsumerAlertDetails.Builder setDescription(@q0 String str) {
        this.zzb = str;
        return this;
    }

    @Override // com.google.android.libraries.places.api.model.ConsumerAlertDetails.Builder
    public final ConsumerAlertDetails.Builder setTitle(@q0 String str) {
        this.zza = str;
        return this;
    }
}