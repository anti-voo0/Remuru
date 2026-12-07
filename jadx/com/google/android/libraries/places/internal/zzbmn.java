package com.google.android.libraries.places.internal;

import com.google.common.base.j0;
import java.util.Collections;
import tb.h;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzbmn {
    private zzbni zza = zzbni.zza(Collections.EMPTY_LIST);
    private final zzbik zzb = zzbik.zza;

    @h
    private zzbmk zzc;

    zzbmn() {
    }

    public final zzbmn zza(zzbni zzbniVar) {
        j0.F(zzbniVar, "StatusOr addresses cannot be null.");
        this.zza = zzbniVar;
        return this;
    }

    public final zzbmn zzb(@h zzbmk zzbmkVar) {
        this.zzc = zzbmkVar;
        return this;
    }

    public final zzbmo zzc() {
        return new zzbmo(this.zza, this.zzb, this.zzc);
    }
}