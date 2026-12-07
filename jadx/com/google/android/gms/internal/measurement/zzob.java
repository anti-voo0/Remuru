package com.google.android.gms.internal.measurement;

import com.google.common.base.c;
import okio.h1;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@22.1.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzob {
    private static boolean zza(byte b10) {
        return b10 > -65;
    }

    static /* synthetic */ void zza(byte b10, byte b11, byte b12, byte b13, char[] cArr, int i10) throws zzlk {
        if (!zza(b11)) {
            if ((((b11 + 112) + (b10 << c.F)) >> 30) == 0 && !zza(b12) && !zza(b13)) {
                int i11 = ((b10 & 7) << 18) | ((b11 & h1.f115764a) << 12) | ((b12 & h1.f115764a) << 6) | (b13 & h1.f115764a);
                cArr[i10] = (char) ((i11 >>> 10) + h1.f115767d);
                cArr[i10 + 1] = (char) ((i11 & 1023) + h1.f115768e);
                return;
            }
        }
        throw zzlk.zzd();
    }

    static /* synthetic */ void zza(byte b10, char[] cArr, int i10) {
        cArr[i10] = (char) b10;
    }

    static /* synthetic */ void zza(byte b10, byte b11, byte b12, char[] cArr, int i10) throws zzlk {
        if (!zza(b11) && ((b10 != -32 || b11 >= -96) && ((b10 != -19 || b11 < -96) && !zza(b12)))) {
            cArr[i10] = (char) (((b10 & c.f81826q) << 12) | ((b11 & h1.f115764a) << 6) | (b12 & h1.f115764a));
            return;
        }
        throw zzlk.zzd();
    }

    static /* synthetic */ void zza(byte b10, byte b11, char[] cArr, int i10) throws zzlk {
        if (b10 >= -62 && !zza(b11)) {
            cArr[i10] = (char) (((b10 & c.I) << 6) | (b11 & h1.f115764a));
            return;
        }
        throw zzlk.zzd();
    }
}