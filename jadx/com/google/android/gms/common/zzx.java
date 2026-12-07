package com.google.android.gms.common;

import android.util.Log;
import androidx.annotation.o0;
import tb.h;
import y5.b;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: classes4.dex */
@b
class zzx {
    private static final zzx zze = new zzx(true, 3, 1, null, null);
    final boolean zza;

    @h
    final String zzb;

    @h
    final Throwable zzc;
    final int zzd;

    private zzx(boolean z10, int i10, int i11, @h String str, @h Throwable th) {
        this.zza = z10;
        this.zzd = i10;
        this.zzb = str;
        this.zzc = th;
    }

    @Deprecated
    static zzx zzb() {
        return zze;
    }

    static zzx zzc(@o0 String str) {
        return new zzx(false, 1, 5, str, null);
    }

    static zzx zzd(@o0 String str, @o0 Throwable th) {
        return new zzx(false, 1, 5, str, th);
    }

    static zzx zzf(int i10) {
        return new zzx(true, i10, 1, null, null);
    }

    static zzx zzg(int i10, int i11, @o0 String str, @h Throwable th) {
        return new zzx(false, i10, i11, str, th);
    }

    @h
    String zza() {
        return this.zzb;
    }

    final void zze() {
        if (this.zza || !Log.isLoggable("GoogleCertificatesRslt", 3)) {
            return;
        }
        if (this.zzc != null) {
            zza();
        } else {
            zza();
        }
    }
}