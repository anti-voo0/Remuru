package com.google.android.libraries.places.internal;

import java.io.IOException;
import java.io.OutputStream;
import kotlin.jvm.internal.Intrinsics;
import qd.l;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzcfc implements zzcfi {

    @l
    private final OutputStream zza;

    @l
    private final zzcfm zzb;

    public zzcfc(@l OutputStream out, @l zzcfm timeout) {
        Intrinsics.p(out, "out");
        Intrinsics.p(timeout, "timeout");
        this.zza = out;
        this.zzb = timeout;
    }

    @Override // com.google.android.libraries.places.internal.zzcfi, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.zza.close();
    }

    @Override // com.google.android.libraries.places.internal.zzcfi, java.io.Flushable
    public final void flush() throws IOException {
        this.zza.flush();
    }

    @l
    public final String toString() {
        OutputStream outputStream = this.zza;
        StringBuilder sb2 = new StringBuilder(String.valueOf(outputStream).length() + 6);
        sb2.append("sink(");
        sb2.append(outputStream);
        sb2.append(")");
        return sb2.toString();
    }

    @Override // com.google.android.libraries.places.internal.zzcfi
    public final void zzc(@l zzceu source, long j10) throws IOException {
        Intrinsics.p(source, "source");
        zzceq.zza(source.zzb(), 0L, j10);
        while (j10 > 0) {
            this.zzb.zzb();
            zzcff zzcffVar = source.zza;
            Intrinsics.m(zzcffVar);
            int iMin = (int) Math.min(j10, zzcffVar.zzc - zzcffVar.zzb);
            this.zza.write(zzcffVar.zza, zzcffVar.zzb, iMin);
            zzcffVar.zzb += iMin;
            long j11 = iMin;
            source.zzd(source.zzb() - j11);
            j10 -= j11;
            if (zzcffVar.zzb == zzcffVar.zzc) {
                source.zza = zzcffVar.zzb();
                zzcfg.zzb(zzcffVar);
            }
        }
    }
}