package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class zzbny implements zzbxf {
    @Override // com.google.android.libraries.places.internal.zzbxf, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @Override // com.google.android.libraries.places.internal.zzbxf
    public boolean zza() {
        return false;
    }

    @Override // com.google.android.libraries.places.internal.zzbxf
    public void zzb() {
    }

    @Override // com.google.android.libraries.places.internal.zzbxf
    public void zzc() {
        throw new UnsupportedOperationException();
    }

    protected final void zzd(int i10) {
        if (zzf() < i10) {
            throw new IndexOutOfBoundsException();
        }
    }
}