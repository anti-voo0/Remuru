package com.google.android.libraries.places.api.model;

import androidx.annotation.q0;
import com.google.android.libraries.places.api.model.ConsumerAlert;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzq extends ConsumerAlert.Builder {
    private String zza;
    private ConsumerAlertDetails zzb;
    private String zzc;

    zzq() {
    }

    @Override // com.google.android.libraries.places.api.model.ConsumerAlert.Builder
    public final ConsumerAlert build() {
        return new zzcx(this.zza, this.zzb, this.zzc);
    }

    @Override // com.google.android.libraries.places.api.model.ConsumerAlert.Builder
    public final ConsumerAlert.Builder setDetails(@q0 ConsumerAlertDetails consumerAlertDetails) {
        this.zzb = consumerAlertDetails;
        return this;
    }

    @Override // com.google.android.libraries.places.api.model.ConsumerAlert.Builder
    public final ConsumerAlert.Builder setLanguageCode(@q0 String str) {
        this.zzc = str;
        return this;
    }

    @Override // com.google.android.libraries.places.api.model.ConsumerAlert.Builder
    public final ConsumerAlert.Builder setOverview(@q0 String str) {
        this.zza = str;
        return this;
    }
}