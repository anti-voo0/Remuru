package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@22.1.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zznn implements Iterator<Map.Entry<Object, Object>> {
    private int zza;
    private boolean zzb;
    private Iterator<Map.Entry<Object, Object>> zzc;
    private final /* synthetic */ zzne zzd;

    private final Iterator<Map.Entry<Object, Object>> zza() {
        if (this.zzc == null) {
            this.zzc = zzne.zzb(this.zzd).entrySet().iterator();
        }
        return this.zzc;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.zza + 1 < zzne.zza(this.zzd) || (!zzne.zzb(this.zzd).isEmpty() && zza().hasNext());
    }

    @Override // java.util.Iterator
    public final /* synthetic */ Map.Entry<Object, Object> next() {
        this.zzb = true;
        int i10 = this.zza + 1;
        this.zza = i10;
        return i10 < zzne.zza(this.zzd) ? (zznk) zzne.zze(this.zzd)[this.zza] : zza().next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.zzb) {
            throw new IllegalStateException("remove() was called before next()");
        }
        this.zzb = false;
        zzne.zzd(this.zzd);
        if (this.zza >= zzne.zza(this.zzd)) {
            zza().remove();
            return;
        }
        zzne zzneVar = this.zzd;
        int i10 = this.zza;
        this.zza = i10 - 1;
        zzne.zza(zzneVar, i10);
    }

    private zznn(zzne zzneVar) {
        this.zzd = zzneVar;
        this.zza = -1;
    }
}