package com.google.android.libraries.places.internal;

import java.io.IOException;
import java.io.InputStream;
import kotlin.jvm.internal.Intrinsics;
import qd.l;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzcez implements zzcfk {

    @l
    private final InputStream zza;

    @l
    private final zzcfm zzb;

    public zzcez(@l InputStream input, @l zzcfm timeout) {
        Intrinsics.p(input, "input");
        Intrinsics.p(timeout, "timeout");
        this.zza = input;
        this.zzb = timeout;
    }

    @Override // com.google.android.libraries.places.internal.zzcfk, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.zza.close();
    }

    @l
    public final String toString() {
        InputStream inputStream = this.zza;
        StringBuilder sb2 = new StringBuilder(String.valueOf(inputStream).length() + 8);
        sb2.append("source(");
        sb2.append(inputStream);
        sb2.append(")");
        return sb2.toString();
    }

    @Override // com.google.android.libraries.places.internal.zzcfk
    public final long zza(@l zzceu sink, long j10) throws IOException {
        Intrinsics.p(sink, "sink");
        try {
            this.zzb.zzb();
            zzcff zzcffVarZzE = sink.zzE(1);
            int i10 = this.zza.read(zzcffVarZzE.zza, zzcffVarZzE.zzc, (int) Math.min(j10, 8192 - zzcffVarZzE.zzc));
            if (i10 != -1) {
                zzcffVarZzE.zzc += i10;
                long j11 = i10;
                sink.zzd(sink.zzb() + j11);
                return j11;
            }
            if (zzcffVarZzE.zzb != zzcffVarZzE.zzc) {
                return -1L;
            }
            sink.zza = zzcffVarZzE.zzb();
            zzcfg.zzb(zzcffVarZzE);
            return -1L;
        } catch (AssertionError e10) {
            if (zzcfb.zza(e10)) {
                throw new IOException(e10);
            }
            throw e10;
        }
    }
}