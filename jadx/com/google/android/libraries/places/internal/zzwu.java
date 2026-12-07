package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzwu extends RuntimeException {
    private zzwu(String str, String str2) {
        super(str);
    }

    public static zzwu zza(String str, String str2, int i10, int i11) {
        return new zzwu(zze(str, str2, i10, i11), str2);
    }

    public static zzwu zzb(String str, String str2, int i10) {
        return new zzwu(zze(str, str2, i10, i10 + 1), str2);
    }

    public static zzwu zzc(String str, String str2, int i10) {
        return new zzwu(zze(str, str2, i10, -1), str2);
    }

    public static zzwu zzd(String str, String str2) {
        return new zzwu(str, str2);
    }

    private static String zze(String str, String str2, int i10, int i11) {
        if (i11 < 0) {
            i11 = str2.length();
        }
        StringBuilder sb2 = new StringBuilder(str);
        sb2.append(": ");
        if (i10 > 8) {
            sb2.append("...");
            sb2.append((CharSequence) str2, i10 - 5, i10);
        } else {
            sb2.append((CharSequence) str2, 0, i10);
        }
        sb2.append('[');
        sb2.append(str2.substring(i10, i11));
        sb2.append(']');
        if (str2.length() - i11 > 8) {
            sb2.append((CharSequence) str2, i11, i11 + 5);
            sb2.append("...");
        } else {
            sb2.append((CharSequence) str2, i11, str2.length());
        }
        return sb2.toString();
    }

    @Override // java.lang.Throwable
    public final synchronized Throwable fillInStackTrace() {
        return this;
    }
}