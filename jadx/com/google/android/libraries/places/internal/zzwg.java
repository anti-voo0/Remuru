package com.google.android.libraries.places.internal;

import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzwg implements Iterator {
    final /* synthetic */ zzwh zza;
    private int zzb;

    zzwg(zzwh zzwhVar) {
        Objects.requireNonNull(zzwhVar);
        this.zza = zzwhVar;
        this.zzb = 0;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i10 = this.zzb;
        zzwh zzwhVar = this.zza;
        return i10 < zzwhVar.zzc() - zzwhVar.zzb();
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i10 = this.zzb;
        zzwh zzwhVar = this.zza;
        if (i10 >= zzwhVar.zzc() - zzwhVar.zzb()) {
            throw new NoSuchElementException();
        }
        zzwi zzwiVar = zzwhVar.zzb;
        Object obj = zzwiVar.zzb()[zzwhVar.zzb() + i10];
        this.zzb = i10 + 1;
        return obj;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}