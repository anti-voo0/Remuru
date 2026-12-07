package com.google.android.libraries.places.internal;

import okio.h1;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzbgc {
    static /* synthetic */ boolean zza(byte b10) {
        return b10 >= 0;
    }

    static /* synthetic */ void zzb(byte b10, byte b11, char[] cArr, int i10) throws zzbdz {
        if (b10 < -62 || zze(b11)) {
            throw new zzbdz("Protocol message had invalid UTF-8.");
        }
        cArr[i10] = (char) (((b10 & com.google.common.base.c.I) << 6) | (b11 & h1.f115764a));
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0013  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0016 A[PHI: r2
      0x0016: PHI (r2v3 byte) = (r2v2 byte), (r2v9 byte) binds: [B:9:0x0011, B:11:0x0015] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static /* synthetic */ void zzc(byte b10, byte b11, byte b12, char[] cArr, int i10) throws zzbdz {
        if (!zze(b11)) {
            if (b10 != -32) {
                if (b10 != -19) {
                    if (!zze(b12)) {
                        cArr[i10] = (char) (((b10 & com.google.common.base.c.f81826q) << 12) | ((b11 & h1.f115764a) << 6) | (b12 & h1.f115764a));
                        return;
                    }
                } else if (b11 < -96) {
                    b10 = -19;
                    if (!zze(b12)) {
                    }
                }
            } else if (b11 >= -96) {
                b10 = -32;
                if (b10 != -19) {
                }
            }
        }
        throw new zzbdz("Protocol message had invalid UTF-8.");
    }

    static /* synthetic */ void zzd(byte b10, byte b11, byte b12, byte b13, char[] cArr, int i10) throws zzbdz {
        if (!zze(b11)) {
            if ((((b11 + 112) + (b10 << com.google.common.base.c.F)) >> 30) == 0 && !zze(b12) && !zze(b13)) {
                int i11 = ((b10 & 7) << 18) | ((b11 & h1.f115764a) << 12) | ((b12 & h1.f115764a) << 6) | (b13 & h1.f115764a);
                cArr[i10] = (char) ((i11 >>> 10) + h1.f115767d);
                cArr[i10 + 1] = (char) ((i11 & 1023) + h1.f115768e);
                return;
            }
        }
        throw new zzbdz("Protocol message had invalid UTF-8.");
    }

    private static boolean zze(byte b10) {
        return b10 > -65;
    }
}