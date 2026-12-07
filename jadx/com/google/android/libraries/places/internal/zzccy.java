package com.google.android.libraries.places.internal;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import org.objectweb.asm.w;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzccy {
    private static final int[] zza = {8184, 8388568, 268435426, 268435427, 268435428, 268435429, 268435430, 268435431, 268435432, 16777194, 1073741820, 268435433, 268435434, 1073741821, 268435435, 268435436, 268435437, 268435438, 268435439, 268435440, 268435441, 268435442, 1073741822, 268435443, 268435444, 268435445, 268435446, 268435447, 268435448, 268435449, 268435450, 268435451, 20, 1016, 1017, 4090, 8185, 21, 248, 2042, 1018, 1019, 249, 2043, 250, 22, 23, 24, 0, 1, 2, 25, 26, 27, 28, 29, 30, 31, 92, 251, 32764, 32, 4091, 1020, 8186, 33, 93, 94, 95, 96, 97, 98, 99, 100, 101, 102, w.P1, 104, 105, w.S1, w.T1, 108, 109, w.W1, w.X1, w.Y1, w.Z1, w.f117640a2, 252, w.f117645b2, 253, 8187, 524272, 8188, 16380, 34, 32765, 3, 35, 4, 36, 5, 37, 38, 39, 6, 116, w.f117655d2, 40, 41, 42, 7, 43, w.f117660e2, 44, 8, 9, 45, w.f117665f2, 120, w.f117675h2, 122, w.f117685j2, 32766, 2044, 16381, 8189, 268435452, 1048550, 4194258, 1048551, 1048552, 4194259, 4194260, 4194261, 8388569, 4194262, 8388570, 8388571, 8388572, 8388573, 8388574, 16777195, 8388575, 16777196, 16777197, 4194263, 8388576, 16777198, 8388577, 8388578, 8388579, 8388580, 2097116, 4194264, 8388581, 4194265, 8388582, 8388583, 16777199, 4194266, 2097117, 1048553, 4194267, 4194268, 8388584, 8388585, 2097118, 8388586, 4194269, 4194270, 16777200, 2097119, 4194271, 8388587, 8388588, 2097120, 2097121, 4194272, 2097122, 8388589, 4194273, 8388590, 8388591, 1048554, 4194274, 4194275, 4194276, 8388592, 4194277, 4194278, 8388593, 67108832, 67108833, 1048555, 524273, 4194279, 8388594, 4194280, 33554412, 67108834, 67108835, 67108836, 134217694, 134217695, 67108837, 16777201, 33554413, 524274, 2097123, 67108838, 134217696, 134217697, 67108839, 134217698, 16777202, 2097124, 2097125, 67108840, 67108841, 268435453, 134217699, 134217700, 134217701, 1048556, 16777203, 1048557, 2097126, 4194281, 2097127, 2097128, 8388595, 4194282, 4194283, 33554414, 33554415, 16777204, 16777205, 67108842, 8388596, 67108843, 134217702, 67108844, 67108845, 134217703, 134217704, 134217705, 134217706, 134217707, 268435454, 134217708, 134217709, 134217710, 134217711, 134217712, 67108846};
    private static final byte[] zzb = {13, com.google.common.base.c.A, com.google.common.base.c.F, com.google.common.base.c.F, com.google.common.base.c.F, com.google.common.base.c.F, com.google.common.base.c.F, com.google.common.base.c.F, com.google.common.base.c.F, com.google.common.base.c.B, com.google.common.base.c.H, com.google.common.base.c.F, com.google.common.base.c.F, com.google.common.base.c.H, com.google.common.base.c.F, com.google.common.base.c.F, com.google.common.base.c.F, com.google.common.base.c.F, com.google.common.base.c.F, com.google.common.base.c.F, com.google.common.base.c.F, com.google.common.base.c.F, com.google.common.base.c.H, com.google.common.base.c.F, com.google.common.base.c.F, com.google.common.base.c.F, com.google.common.base.c.F, com.google.common.base.c.F, com.google.common.base.c.F, com.google.common.base.c.F, com.google.common.base.c.F, com.google.common.base.c.F, 6, 10, 10, com.google.common.base.c.f81823n, 13, 6, 8, com.google.common.base.c.f81822m, 10, 10, 8, com.google.common.base.c.f81822m, 8, 6, 6, 6, 5, 5, 5, 6, 6, 6, 6, 6, 6, 6, 7, 8, com.google.common.base.c.f81826q, 6, com.google.common.base.c.f81823n, 10, 13, 6, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 8, 7, 8, 13, 19, 13, com.google.common.base.c.f81825p, 6, com.google.common.base.c.f81826q, 5, 6, 5, 6, 5, 6, 6, 6, 5, 7, 7, 6, 6, 6, 5, 6, 7, 6, 5, 5, 6, 7, 7, 7, 7, 7, com.google.common.base.c.f81826q, com.google.common.base.c.f81822m, com.google.common.base.c.f81825p, 13, com.google.common.base.c.F, com.google.common.base.c.f81833x, com.google.common.base.c.f81835z, com.google.common.base.c.f81833x, com.google.common.base.c.f81833x, com.google.common.base.c.f81835z, com.google.common.base.c.f81835z, com.google.common.base.c.f81835z, com.google.common.base.c.A, com.google.common.base.c.f81835z, com.google.common.base.c.A, com.google.common.base.c.A, com.google.common.base.c.A, com.google.common.base.c.A, com.google.common.base.c.A, com.google.common.base.c.B, com.google.common.base.c.A, com.google.common.base.c.B, com.google.common.base.c.B, com.google.common.base.c.f81835z, com.google.common.base.c.A, com.google.common.base.c.B, com.google.common.base.c.A, com.google.common.base.c.A, com.google.common.base.c.A, com.google.common.base.c.A, com.google.common.base.c.f81834y, com.google.common.base.c.f81835z, com.google.common.base.c.A, com.google.common.base.c.f81835z, com.google.common.base.c.A, com.google.common.base.c.A, com.google.common.base.c.B, com.google.common.base.c.f81835z, com.google.common.base.c.f81834y, com.google.common.base.c.f81833x, com.google.common.base.c.f81835z, com.google.common.base.c.f81835z, com.google.common.base.c.A, com.google.common.base.c.A, com.google.common.base.c.f81834y, com.google.common.base.c.A, com.google.common.base.c.f81835z, com.google.common.base.c.f81835z, com.google.common.base.c.B, com.google.common.base.c.f81834y, com.google.common.base.c.f81835z, com.google.common.base.c.A, com.google.common.base.c.A, com.google.common.base.c.f81834y, com.google.common.base.c.f81834y, com.google.common.base.c.f81835z, com.google.common.base.c.f81834y, com.google.common.base.c.A, com.google.common.base.c.f81835z, com.google.common.base.c.A, com.google.common.base.c.A, com.google.common.base.c.f81833x, com.google.common.base.c.f81835z, com.google.common.base.c.f81835z, com.google.common.base.c.f81835z, com.google.common.base.c.A, com.google.common.base.c.f81835z, com.google.common.base.c.f81835z, com.google.common.base.c.A, 26, 26, com.google.common.base.c.f81833x, 19, com.google.common.base.c.f81835z, com.google.common.base.c.A, com.google.common.base.c.f81835z, com.google.common.base.c.C, 26, 26, 26, 27, 27, 26, com.google.common.base.c.B, com.google.common.base.c.C, 19, com.google.common.base.c.f81834y, 26, 27, 27, 26, 27, com.google.common.base.c.B, com.google.common.base.c.f81834y, com.google.common.base.c.f81834y, 26, 26, com.google.common.base.c.F, 27, 27, 27, com.google.common.base.c.f81833x, com.google.common.base.c.B, com.google.common.base.c.f81833x, com.google.common.base.c.f81834y, com.google.common.base.c.f81835z, com.google.common.base.c.f81834y, com.google.common.base.c.f81834y, com.google.common.base.c.A, com.google.common.base.c.f81835z, com.google.common.base.c.f81835z, com.google.common.base.c.C, com.google.common.base.c.C, com.google.common.base.c.B, com.google.common.base.c.B, 26, com.google.common.base.c.A, 26, 27, 26, 26, 27, 27, 27, 27, 27, com.google.common.base.c.F, 27, 27, 27, 27, 27, 26};
    private static final zzccy zzc = new zzccy();
    private final zzccx zzd = new zzccx();

    private zzccy() {
        for (int i10 = 0; i10 < 256; i10++) {
            int i11 = zza[i10];
            int i12 = zzb[i10];
            zzccx zzccxVar = new zzccx(i10, i12);
            zzccx zzccxVar2 = this.zzd;
            while (i12 > 8) {
                i12 -= 8;
                int i13 = (i11 >>> i12) & 255;
                if (zzccxVar2.zza() == null) {
                    throw new IllegalStateException("invalid dictionary: prefix not unique");
                }
                if (zzccxVar2.zza()[i13] == null) {
                    zzccxVar2.zza()[i13] = new zzccx();
                }
                zzccxVar2 = zzccxVar2.zza()[i13];
            }
            int i14 = 8 - i12;
            int i15 = (i11 << i14) & 255;
            for (int i16 = i15; i16 < (1 << i14) + i15; i16++) {
                zzccxVar2.zza()[i16] = zzccxVar;
            }
        }
    }

    public static zzccy zza() {
        return zzc;
    }

    final byte[] zzb(byte[] bArr) throws IOException {
        int i10;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        zzccx zzccxVar = this.zzd;
        int i11 = 0;
        zzccx zzccxVar2 = zzccxVar;
        int i12 = 0;
        int iZzc = 0;
        while (i11 < bArr.length) {
            int i13 = bArr[i11] & 255;
            int i14 = i12 << 8;
            iZzc += 8;
            while (true) {
                i10 = i14 | i13;
                if (iZzc >= 8) {
                    int i15 = iZzc - 8;
                    zzccxVar2 = zzccxVar2.zza()[(i10 >>> i15) & 255];
                    if (zzccxVar2.zza() == null) {
                        byteArrayOutputStream.write(zzccxVar2.zzb());
                        iZzc -= zzccxVar2.zzc();
                        zzccxVar2 = zzccxVar;
                    } else {
                        iZzc = i15;
                    }
                }
            }
            i11++;
            i12 = i10;
        }
        while (iZzc > 0) {
            zzccx zzccxVar3 = zzccxVar2.zza()[(i12 << (8 - iZzc)) & 255];
            if (zzccxVar3.zza() != null || zzccxVar3.zzc() > iZzc) {
                break;
            }
            byteArrayOutputStream.write(zzccxVar3.zzb());
            iZzc -= zzccxVar3.zzc();
            zzccxVar2 = zzccxVar;
        }
        return byteArrayOutputStream.toByteArray();
    }
}