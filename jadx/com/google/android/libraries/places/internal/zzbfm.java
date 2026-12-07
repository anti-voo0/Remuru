package com.google.android.libraries.places.internal;

import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzbfm implements Iterator {
    final /* synthetic */ zzbfo zza;
    private int zzb;
    private boolean zzc;
    private Iterator zzd;

    /* synthetic */ zzbfm(zzbfo zzbfoVar, byte[] bArr) {
        Objects.requireNonNull(zzbfoVar);
        this.zza = zzbfoVar;
        this.zzb = -1;
    }

    private final Iterator zza() {
        if (this.zzd == null) {
            this.zzd = this.zza.zzk().entrySet().iterator();
        }
        return this.zzd;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i10 = this.zzb + 1;
        zzbfo zzbfoVar = this.zza;
        if (i10 >= zzbfoVar.zzj()) {
            return !zzbfoVar.zzk().isEmpty() && zza().hasNext();
        }
        return true;
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        this.zzc = true;
        int i10 = this.zzb + 1;
        this.zzb = i10;
        zzbfo zzbfoVar = this.zza;
        return i10 < zzbfoVar.zzj() ? (zzbfl) zzbfoVar.zzi()[i10] : (Map.Entry) zza().next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.zzc) {
            throw new IllegalStateException("remove() was called before next()");
        }
        this.zzc = false;
        zzbfo zzbfoVar = this.zza;
        zzbfoVar.zzh();
        int i10 = this.zzb;
        if (i10 >= zzbfoVar.zzj()) {
            zza().remove();
        } else {
            this.zzb = i10 - 1;
            zzbfoVar.zzg(i10);
        }
    }
}