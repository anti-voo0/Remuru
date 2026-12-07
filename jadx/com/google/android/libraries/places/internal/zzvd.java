package com.google.android.libraries.places.internal;

import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzvd implements Iterator {
    final /* synthetic */ zzve zza;
    private final zztr zzb;
    private int zzc;
    private int zzd;

    /* synthetic */ zzvd(zzve zzveVar, zztr zztrVar, int i10, byte[] bArr) {
        Objects.requireNonNull(zzveVar);
        this.zza = zzveVar;
        this.zzb = zztrVar;
        int i11 = i10 & 31;
        this.zzc = i11;
        this.zzd = i10 >>> (i11 + 5);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.zzc >= 0;
    }

    @Override // java.util.Iterator
    public final Object next() {
        Object objZze = this.zzb.zze(this.zza.zze(this.zzc));
        int i10 = this.zzd;
        if (i10 == 0) {
            this.zzc = -1;
            return objZze;
        }
        int iNumberOfTrailingZeros = Integer.numberOfTrailingZeros(i10) + 1;
        this.zzd >>>= iNumberOfTrailingZeros;
        this.zzc += iNumberOfTrailingZeros;
        return objZze;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}