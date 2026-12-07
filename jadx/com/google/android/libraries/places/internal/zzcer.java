package com.google.android.libraries.places.internal;

import java.io.IOException;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzcer implements zzcfi {
    final /* synthetic */ zzcfi zza;

    zzcer(zzcet zzcetVar, zzcfi zzcfiVar) {
        this.zza = zzcfiVar;
    }

    @Override // com.google.android.libraries.places.internal.zzcfi, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        try {
            this.zza.close();
            Unit unit = Unit.f107790a;
        } catch (IOException e10) {
            throw e10;
        } finally {
            zzcet.zza();
        }
    }

    @Override // com.google.android.libraries.places.internal.zzcfi, java.io.Flushable
    public final void flush() {
        try {
            this.zza.flush();
            Unit unit = Unit.f107790a;
        } catch (IOException e10) {
            throw e10;
        } finally {
            zzcet.zza();
        }
    }

    public final String toString() {
        zzcfi zzcfiVar = this.zza;
        StringBuilder sb2 = new StringBuilder(zzcfiVar.toString().length() + 19);
        sb2.append("AsyncTimeout.sink(");
        sb2.append(zzcfiVar);
        sb2.append(")");
        return sb2.toString();
    }

    @Override // com.google.android.libraries.places.internal.zzcfi
    public final void zzc(zzceu source, long j10) {
        Intrinsics.p(source, "source");
        zzceq.zza(source.zzb(), 0L, j10);
        while (true) {
            long j11 = 0;
            if (j10 <= 0) {
                return;
            }
            zzcff zzcffVar = source.zza;
            Intrinsics.m(zzcffVar);
            while (true) {
                if (j11 >= 65536) {
                    break;
                }
                j11 += (long) (zzcffVar.zzc - zzcffVar.zzb);
                if (j11 >= j10) {
                    j11 = j10;
                    break;
                } else {
                    zzcffVar = zzcffVar.zzf;
                    Intrinsics.m(zzcffVar);
                }
            }
            try {
                try {
                    this.zza.zzc(source, j11);
                    Unit unit = Unit.f107790a;
                    zzcet.zza();
                    j10 -= j11;
                } catch (IOException e10) {
                    zzcet.zza();
                    throw e10;
                }
            } catch (Throwable th) {
                zzcet.zza();
                throw th;
            }
        }
    }
}