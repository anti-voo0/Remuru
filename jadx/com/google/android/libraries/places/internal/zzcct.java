package com.google.android.libraries.places.internal;

import androidx.fragment.app.v0;
import com.hivemq.client.internal.shaded.io.netty.util.internal.StringUtil;
import java.util.Locale;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzcct {
    private static final String[] zza = {"DATA", "HEADERS", "PRIORITY", "RST_STREAM", "SETTINGS", "PUSH_PROMISE", "PING", "GOAWAY", "WINDOW_UPDATE", "CONTINUATION"};
    private static final String[] zzb = new String[64];
    private static final String[] zzc = new String[256];

    static {
        int i10 = 0;
        for (int i11 = 0; i11 < 256; i11++) {
            zzc[i11] = String.format("%8s", Integer.toBinaryString(i11)).replace(StringUtil.SPACE, '0');
        }
        String[] strArr = zzb;
        strArr[0] = "";
        strArr[1] = "END_STREAM";
        int[] iArr = {1};
        strArr[8] = "PADDED";
        for (int i12 = 0; i12 <= 0; i12++) {
            int i13 = iArr[i12];
            String[] strArr2 = zzb;
            strArr2[i13 | 8] = String.valueOf(strArr2[i13]).concat("|PADDED");
        }
        String[] strArr3 = zzb;
        strArr3[4] = "END_HEADERS";
        strArr3[32] = "PRIORITY";
        strArr3[36] = "END_HEADERS|PRIORITY";
        int[] iArr2 = {4, 32, 36};
        int i14 = 0;
        while (i14 < 3) {
            int i15 = iArr2[i14];
            for (int i16 = i10; i16 <= 0; i16++) {
                int i17 = iArr[i16];
                int i18 = i17 | i15;
                String[] strArr4 = zzb;
                String str = strArr4[i17];
                String str2 = strArr4[i15];
                strArr4[i18] = v0.a(new StringBuilder(String.valueOf(str).length() + 1 + String.valueOf(str2).length()), str, "|", str2);
                int i19 = i18 | 8;
                String str3 = strArr4[i17];
                String str4 = strArr4[i15];
                StringBuilder sb2 = new StringBuilder(String.valueOf(str4).length() + String.valueOf(str3).length() + 1 + 7);
                sb2.append(str3);
                sb2.append("|");
                sb2.append(str4);
                sb2.append("|PADDED");
                strArr4[i19] = sb2.toString();
            }
            i14++;
            i10 = 0;
        }
        for (int i20 = 0; i20 < 64; i20++) {
            String[] strArr5 = zzb;
            if (strArr5[i20] == null) {
                strArr5[i20] = zzc[i20];
            }
        }
    }

    zzcct() {
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0068  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static String zza(boolean z10, int i10, int i11, byte b10, byte b11) {
        String strReplace;
        String str = b10 < 10 ? zza[b10] : String.format("0x%02x", Byte.valueOf(b10));
        if (b11 == 0) {
            strReplace = "";
        } else if (b10 == 2 || b10 == 3) {
            strReplace = zzc[b11];
        } else if (b10 == 4 || b10 == 6) {
            strReplace = b11 == 1 ? "ACK" : zzc[b11];
        } else if (b10 != 7 && b10 != 8) {
            String str2 = b11 < 64 ? zzb[b11] : zzc[b11];
            if (b10 == 5) {
                strReplace = (b11 & 4) != 0 ? str2.replace("HEADERS", "PUSH_PROMISE") : str2;
            } else if (b10 == 0 && (b11 & 32) != 0) {
                strReplace = str2.replace("PRIORITY", "COMPRESSED");
            }
        }
        return String.format(Locale.US, "%s 0x%08x %5d %-13s %s", true != z10 ? ">>" : "<<", Integer.valueOf(i10), Integer.valueOf(i11), str, strReplace);
    }
}