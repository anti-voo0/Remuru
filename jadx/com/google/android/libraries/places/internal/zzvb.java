package com.google.android.libraries.places.internal;

import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzvb implements Iterator {
    final /* synthetic */ zzvc zza;
    private int zzb;

    zzvb(zzvc zzvcVar) {
        Objects.requireNonNull(zzvcVar);
        this.zza = zzvcVar;
        this.zzb = 0;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.zzb < this.zza.zza.zzg();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        int i10 = this.zzb;
        this.zzb = i10 + 1;
        zzve zzveVar = this.zza.zza;
        return zzveVar.zzd(zzveVar.zzf()[i10] & 31);
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}