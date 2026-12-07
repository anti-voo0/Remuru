package com.google.android.libraries.places.internal;

import com.google.common.base.j0;
import r5.c;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
@c.a
public abstract class zzmt {
    abstract zzmt zzb(int i10);

    public abstract zzmt zzc(zzmu zzmuVar);

    abstract zzmv zzd();

    public final zzmv zze() {
        zzmv zzmvVarZzd = zzd();
        j0.e(!zzmvVarZzd.zza().isEmpty(), "Package name must not be empty.");
        return zzmvVarZzd;
    }
}