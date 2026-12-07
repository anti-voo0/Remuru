package com.google.android.libraries.places.internal;

import com.google.common.base.j0;
import java.io.IOException;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
class zzcal implements zzccn {
    private final zzccn zza;

    public zzcal(zzccn zzccnVar) {
        j0.F(zzccnVar, "delegate");
        this.zza = zzccnVar;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.zza.close();
    }

    @Override // com.google.android.libraries.places.internal.zzccn
    public void zza(zzccz zzcczVar) throws IOException {
        this.zza.zza(zzcczVar);
    }

    @Override // com.google.android.libraries.places.internal.zzccn
    public void zzb(int i10, zzcck zzcckVar) throws IOException {
        this.zza.zzb(i10, zzcckVar);
    }

    @Override // com.google.android.libraries.places.internal.zzccn
    public void zzc(boolean z10, int i10, int i11) throws IOException {
        this.zza.zzc(z10, i10, i11);
    }

    @Override // com.google.android.libraries.places.internal.zzccn
    public final void zzd() throws IOException {
        this.zza.zzd();
    }

    @Override // com.google.android.libraries.places.internal.zzccn
    public final void zze() throws IOException {
        this.zza.zze();
    }

    @Override // com.google.android.libraries.places.internal.zzccn
    public final void zzf(boolean z10, boolean z11, int i10, int i11, List list) throws IOException {
        this.zza.zzf(false, false, i10, 0, list);
    }

    @Override // com.google.android.libraries.places.internal.zzccn
    public final int zzg() {
        return this.zza.zzg();
    }

    @Override // com.google.android.libraries.places.internal.zzccn
    public final void zzh(boolean z10, int i10, zzceu zzceuVar, int i11) throws IOException {
        this.zza.zzh(z10, i10, zzceuVar, i11);
    }

    @Override // com.google.android.libraries.places.internal.zzccn
    public final void zzi(zzccz zzcczVar) throws IOException {
        this.zza.zzi(zzcczVar);
    }

    @Override // com.google.android.libraries.places.internal.zzccn
    public final void zzj(int i10, zzcck zzcckVar, byte[] bArr) throws IOException {
        this.zza.zzj(0, zzcckVar, bArr);
    }

    @Override // com.google.android.libraries.places.internal.zzccn
    public final void zzk(int i10, long j10) throws IOException {
        this.zza.zzk(i10, j10);
    }
}