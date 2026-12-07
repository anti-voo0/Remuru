package com.google.android.libraries.places.internal;

import com.google.common.base.j0;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzbkk {
    private Object zza;

    private zzbkk() {
        throw null;
    }

    public final zzbkk zza(Object obj) {
        j0.F(obj, "config");
        this.zza = obj;
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final zzbkl zzb() {
        j0.h0(this.zza != null, "config is not set");
        return new zzbkl(zzbng.zza, this.zza, null, 0 == true ? 1 : 0);
    }

    /* synthetic */ zzbkk(byte[] bArr) {
    }
}