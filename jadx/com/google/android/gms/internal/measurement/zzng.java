package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@22.1.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzng implements Iterator<Map.Entry<Object, Object>> {
    private int zza;
    private Iterator<Map.Entry<Object, Object>> zzb;
    private final /* synthetic */ zzne zzc;

    private final Iterator<Map.Entry<Object, Object>> zza() {
        if (this.zzb == null) {
            this.zzb = zzne.zzc(this.zzc).entrySet().iterator();
        }
        return this.zzb;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i10 = this.zza;
        return (i10 > 0 && i10 <= zzne.zza(this.zzc)) || zza().hasNext();
    }

    @Override // java.util.Iterator
    public final /* synthetic */ Map.Entry<Object, Object> next() {
        if (zza().hasNext()) {
            return zza().next();
        }
        Object[] objArrZze = zzne.zze(this.zzc);
        int i10 = this.zza - 1;
        this.zza = i10;
        return (zznk) objArrZze[i10];
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }

    private zzng(zzne zzneVar) {
        this.zzc = zzneVar;
        this.zza = zzne.zza(zzneVar);
    }
}