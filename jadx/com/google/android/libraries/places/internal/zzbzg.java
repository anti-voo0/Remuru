package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzbzg extends zzbze {
    private zzbzg() {
        throw null;
    }

    @Override // com.google.android.libraries.places.internal.zzbze
    public final boolean zza(zzbzh zzbzhVar, int i10, int i11) {
        synchronized (zzbzhVar) {
            try {
                if (zzbzhVar.zza() != 0) {
                    return false;
                }
                zzbzhVar.zzb(-1);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.libraries.places.internal.zzbze
    public final void zzb(zzbzh zzbzhVar, int i10) {
        synchronized (zzbzhVar) {
            zzbzhVar.zzb(0);
        }
    }

    /* synthetic */ zzbzg(byte[] bArr) {
        super(null);
    }
}