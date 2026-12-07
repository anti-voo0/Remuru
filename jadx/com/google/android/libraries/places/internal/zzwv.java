package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class zzwv extends zzwt {
    private static final String zza;

    static {
        String property;
        try {
            property = System.getProperty("line.separator");
        } catch (SecurityException unused) {
        }
        if (!property.matches("\\n|\\r(?:\\n)?")) {
            property = "\n";
        }
        zza = property;
    }

    static int zze(String str, int i10) throws zzwu {
        while (i10 < str.length()) {
            int i11 = i10 + 1;
            if (str.charAt(i10) != '%') {
                i10 = i11;
            } else {
                if (i11 >= str.length()) {
                    throw zzwu.zzc("trailing unquoted '%' character", str, i10);
                }
                char cCharAt = str.charAt(i11);
                if (cCharAt != '%' && cCharAt != 'n') {
                    return i10;
                }
                i10 += 2;
            }
        }
        return -1;
    }

    abstract int zzb(zzws zzwsVar, int i10, String str, int i11, int i12, int i13) throws zzwu;

    /* JADX WARN: Code restructure failed: missing block: B:45:0x00ad, code lost:
    
        r1 = r15;
        r4 = zze(r3, zzb(r1, r2, r3, r4, r5, r6));
        r15 = r1;
        r1 = r2;
        r0 = r9;
     */
    @Override // com.google.android.libraries.places.internal.zzwt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected final void zzc(zzws zzwsVar) throws zzwu {
        int i10;
        int i11;
        int i12;
        int i13;
        String strZzi = zzwsVar.zzi();
        int iZze = zze(strZzi, 0);
        int i14 = 0;
        int i15 = -1;
        while (iZze >= 0) {
            int i16 = iZze + 1;
            int i17 = i16;
            int i18 = 0;
            while (i17 < strZzi.length()) {
                int i19 = i17 + 1;
                char cCharAt = strZzi.charAt(i17);
                char c10 = (char) (cCharAt - '0');
                if (c10 >= '\n') {
                    if (cCharAt == '$') {
                        if (i17 - i16 == 0) {
                            throw zzwu.zza("missing index", strZzi, iZze, i19);
                        }
                        if (strZzi.charAt(i16) == '0') {
                            throw zzwu.zza("index has leading zero", strZzi, iZze, i19);
                        }
                        int i20 = i18 - 1;
                        if (i19 == strZzi.length()) {
                            throw zzwu.zzc("unterminated parameter", strZzi, iZze);
                        }
                        strZzi.charAt(i19);
                        i13 = i14;
                        i12 = i17 + 2;
                        i10 = i19;
                        i11 = i20;
                    } else if (cCharAt != '<') {
                        int i21 = i14 + 1;
                        i10 = i16;
                        i11 = i14;
                        i12 = i19;
                        i13 = i21;
                    } else {
                        if (i15 == -1) {
                            throw zzwu.zza("invalid relative parameter", strZzi, iZze, i19);
                        }
                        if (i19 == strZzi.length()) {
                            throw zzwu.zzc("unterminated parameter", strZzi, iZze);
                        }
                        strZzi.charAt(i19);
                        i13 = i14;
                        i12 = i17 + 2;
                        i10 = i19;
                        i11 = i15;
                    }
                    int i22 = i12 - 1;
                    while (i22 < strZzi.length()) {
                        if (((char) ((strZzi.charAt(i22) & (-33)) - 65)) < 26) {
                            break;
                        } else {
                            i22++;
                        }
                    }
                    throw zzwu.zzc("unterminated parameter", strZzi, iZze);
                }
                i18 = (i18 * 10) + c10;
                if (i18 >= 1000000) {
                    throw zzwu.zza("index too large", strZzi, iZze, i19);
                }
                i17 = i19;
            }
            throw zzwu.zzc("unterminated parameter", strZzi, iZze);
        }
    }

    @Override // com.google.android.libraries.places.internal.zzwt
    public final void zzd(StringBuilder sb2, String str, int i10, int i11) {
        int i12 = i10;
        while (i10 < i11) {
            int i13 = i10 + 1;
            if (str.charAt(i10) == '%') {
                if (i13 == i11) {
                    break;
                }
                char cCharAt = str.charAt(i13);
                if (cCharAt == '%') {
                    sb2.append((CharSequence) str, i12, i13);
                } else if (cCharAt == 'n') {
                    sb2.append((CharSequence) str, i12, i10);
                    sb2.append(zza);
                }
                i12 = i10 + 2;
                i10 = i12;
            }
            i10 = i13;
        }
        if (i12 < i11) {
            sb2.append((CharSequence) str, i12, i11);
        }
    }
}