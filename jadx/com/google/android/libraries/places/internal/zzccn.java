package com.google.android.libraries.places.internal;

import java.io.Closeable;
import java.io.IOException;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public interface zzccn extends Closeable {
    void zza(zzccz zzcczVar) throws IOException;

    void zzb(int i10, zzcck zzcckVar) throws IOException;

    void zzc(boolean z10, int i10, int i11) throws IOException;

    void zzd() throws IOException;

    void zze() throws IOException;

    void zzf(boolean z10, boolean z11, int i10, int i11, List list) throws IOException;

    int zzg();

    void zzh(boolean z10, int i10, zzceu zzceuVar, int i11) throws IOException;

    void zzi(zzccz zzcczVar) throws IOException;

    void zzj(int i10, zzcck zzcckVar, byte[] bArr) throws IOException;

    void zzk(int i10, long j10) throws IOException;
}