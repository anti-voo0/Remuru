package com.google.android.libraries.places.internal;

import com.hivemq.client.internal.shaded.io.netty.util.internal.StringUtil;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzwr extends zzwv {
    private static final zzwv zza = new zzwr();

    private zzwr() {
    }

    public static zzwv zza() {
        return zza;
    }

    @Override // com.google.android.libraries.places.internal.zzwv
    public final int zzb(zzws zzwsVar, int i10, String str, int i11, int i12, int i13) throws zzwu {
        zzwn zzwnVarZza;
        char cCharAt = str.charAt(i13);
        zzug zzugVarZzb = zzug.zzb(str, i12, i13, (cCharAt & StringUtil.SPACE) == 0);
        zzuf zzufVarZza = zzuf.zza(cCharAt);
        int i14 = i13 + 1;
        if (zzufVarZza != null) {
            if (!zzugVarZzb.zzi(zzufVarZza)) {
                throw zzwu.zza("invalid format specifier", str, i11, i14);
            }
            zzwnVarZza = zzwp.zza(i10, zzufVarZza, zzugVarZzb);
        } else if (cCharAt == 't' || cCharAt == 'T') {
            if (!zzugVarZzb.zzh(160, false)) {
                throw zzwu.zza("invalid format specification", str, i11, i14);
            }
            int i15 = i13 + 2;
            if (i15 > str.length()) {
                throw zzwu.zzb("truncated format specifier", str, i11);
            }
            zzwl zzwlVarZza = zzwl.zza(str.charAt(i14));
            if (zzwlVarZza == null) {
                throw zzwu.zzb("illegal date/time conversion", str, i14);
            }
            zzwnVarZza = zzwm.zza(zzwlVarZza, zzugVarZzb, i10);
            i14 = i15;
        } else {
            if (cCharAt != 'h' && cCharAt != 'H') {
                throw zzwu.zza("invalid format specification", str, i11, i14);
            }
            if (!zzugVarZzb.zzh(160, false)) {
                throw zzwu.zza("invalid format specification", str, i11, i14);
            }
            zzwnVarZza = new zzwq(zzugVarZzb, i10, zzugVarZzb);
        }
        zzwsVar.zzk(i11, i14, zzwnVarZza);
        return i14;
    }
}