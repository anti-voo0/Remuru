package com.google.android.libraries.places.internal;

import com.google.common.io.BaseEncoding;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzbks {
    public static final Charset zza = Charset.forName("US-ASCII");
    public static final BaseEncoding zzb = zzbma.zzb;

    public static zzblw zza(String str, zzbkr zzbkrVar) {
        boolean z10 = false;
        if (!str.isEmpty() && str.charAt(0) == ':') {
            z10 = true;
        }
        int i10 = zzblw.zza;
        return new zzbly(str, z10, zzbkrVar, null);
    }

    public static zzbma zzb(byte[]... bArr) {
        return new zzbma(bArr.length >> 1, bArr);
    }

    public static byte[][] zzc(zzbma zzbmaVar) {
        return zzbmaVar.zze();
    }

    public static int zzd(zzbma zzbmaVar) {
        return zzbmaVar.zza();
    }
}