package com.google.android.gms.common;

import androidx.annotation.o0;
import tb.h;
import y5.b;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: classes4.dex */
@b
public class PackageVerificationResult {
    private final String zza;
    private final boolean zzb;

    @h
    private final String zzc;

    @h
    private final Throwable zzd;

    private PackageVerificationResult(String str, int i10, boolean z10, @h String str2, @h Throwable th) {
        this.zza = str;
        this.zzb = z10;
        this.zzc = str2;
        this.zzd = th;
    }

    @o0
    public static PackageVerificationResult zza(@o0 String str, @o0 String str2, @h Throwable th) {
        return new PackageVerificationResult(str, 1, false, str2, th);
    }

    @o0
    public static PackageVerificationResult zzd(@o0 String str, int i10) {
        return new PackageVerificationResult(str, i10, true, null, null);
    }

    public final void zzb() {
        if (this.zzb) {
            return;
        }
        String str = this.zzc;
        Throwable th = this.zzd;
        String strConcat = "PackageVerificationRslt: ".concat(String.valueOf(str));
        if (th == null) {
            throw new SecurityException(strConcat);
        }
        throw new SecurityException(strConcat, th);
    }

    public final boolean zzc() {
        return this.zzb;
    }
}