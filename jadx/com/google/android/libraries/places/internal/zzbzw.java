package com.google.android.libraries.places.internal;

import androidx.constraintlayout.core.dsl.p;
import com.google.common.io.BaseEncoding;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzbzw {
    private static final Logger zza = Logger.getLogger(zzbzw.class.getName());
    private static final byte[] zzb = "-bin".getBytes(StandardCharsets.US_ASCII);

    private zzbzw() {
    }

    public static byte[][] zza(zzbma zzbmaVar) {
        int length;
        int i10;
        byte[][] bArrZzc = zzbks.zzc(zzbmaVar);
        int i11 = 0;
        int i12 = 0;
        while (true) {
            length = bArrZzc.length;
            if (i11 >= length) {
                break;
            }
            byte[] bArr = bArrZzc[i11];
            byte[] bArr2 = bArrZzc[i11 + 1];
            if (zzc(bArr, zzb)) {
                i10 = i12 + 2;
                bArrZzc[i12] = bArr;
                bArrZzc[i12 + 1] = zzbks.zzb.l(bArr2).getBytes(StandardCharsets.US_ASCII);
            } else {
                for (byte b10 : bArr2) {
                    if (b10 < 32 || b10 > 126) {
                        String str = new String(bArr, StandardCharsets.US_ASCII);
                        Logger logger = zza;
                        Level level = Level.WARNING;
                        String string = Arrays.toString(bArr2);
                        StringBuilder sb2 = new StringBuilder(String.valueOf(string).length() + str.length() + 21 + 34);
                        p.a(sb2, "Metadata key=", str, ", value=", string);
                        sb2.append(" contains invalid ASCII characters");
                        logger.logp(level, "io.grpc.internal.TransportFrameUtil", "toHttp2Headers", sb2.toString());
                        break;
                    }
                }
                i10 = i12 + 2;
                bArrZzc[i12] = bArr;
                bArrZzc[i12 + 1] = bArr2;
            }
            i12 = i10;
            i11 += 2;
        }
        return i12 == length ? bArrZzc : (byte[][]) Arrays.copyOfRange(bArrZzc, 0, i12);
    }

    public static byte[][] zzb(byte[][] bArr) {
        int i10 = 0;
        while (i10 < bArr.length) {
            byte[] bArr2 = bArr[i10];
            int i11 = i10 + 1;
            byte[] bArr3 = bArr[i11];
            byte[] bArr4 = zzb;
            if (zzc(bArr2, bArr4)) {
                for (byte b10 : bArr3) {
                    if (b10 == 44) {
                        ArrayList arrayList = new ArrayList(bArr.length + 10);
                        for (int i12 = 0; i12 < i10; i12++) {
                            arrayList.add(bArr[i12]);
                        }
                        while (i10 < bArr.length) {
                            byte[] bArr5 = bArr[i10];
                            byte[] bArr6 = bArr[i10 + 1];
                            if (zzc(bArr5, bArr4)) {
                                int i13 = 0;
                                int i14 = 0;
                                while (true) {
                                    int length = bArr6.length;
                                    if (i13 <= length) {
                                        if (i13 == length || bArr6[i13] == 44) {
                                            byte[] bArrG = BaseEncoding.d().g(new String(bArr6, i14, i13 - i14, StandardCharsets.US_ASCII));
                                            arrayList.add(bArr5);
                                            arrayList.add(bArrG);
                                            i14 = i13 + 1;
                                        }
                                        i13++;
                                    }
                                }
                            } else {
                                arrayList.add(bArr5);
                                arrayList.add(bArr6);
                            }
                            i10 += 2;
                        }
                        return (byte[][]) arrayList.toArray(new byte[0][]);
                    }
                }
                bArr[i11] = BaseEncoding.d().g(new String(bArr3, StandardCharsets.US_ASCII));
            }
            i10 += 2;
        }
        return bArr;
    }

    private static boolean zzc(byte[] bArr, byte[] bArr2) {
        int length = bArr.length - bArr2.length;
        if (length < 0) {
            return false;
        }
        for (int i10 = length; i10 < bArr.length; i10++) {
            if (bArr[i10] != bArr2[i10 - length]) {
                return false;
            }
        }
        return true;
    }
}