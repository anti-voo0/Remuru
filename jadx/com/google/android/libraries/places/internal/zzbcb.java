package com.google.android.libraries.places.internal;

import java.util.NoSuchElementException;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzbcb extends zzbcc {
    final /* synthetic */ zzbch zza;
    private int zzb;
    private final int zzc;

    zzbcb(zzbch zzbchVar) {
        Objects.requireNonNull(zzbchVar);
        this.zza = zzbchVar;
        this.zzb = 0;
        this.zzc = zzbchVar.zzc();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.zzb < this.zzc;
    }

    @Override // com.google.android.libraries.places.internal.zzbce
    public final byte zza() {
        int i10 = this.zzb;
        if (i10 >= this.zzc) {
            throw new NoSuchElementException();
        }
        this.zzb = i10 + 1;
        return this.zza.zzb(i10);
    }
}