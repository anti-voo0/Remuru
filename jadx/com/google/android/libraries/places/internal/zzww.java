package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzww {
    private static final String[] zza = {"com.google.common.flogger.util.StackWalkerStackGetter", "com.google.common.flogger.util.JavaLangAccessStackGetter"};
    private static final zzxa zzb;

    static {
        zzxa zzxbVar;
        int i10 = 0;
        while (true) {
            if (i10 >= 2) {
                zzxbVar = new zzxb();
                break;
            }
            zzxbVar = null;
            try {
                zzxbVar = (zzxa) Class.forName(zza[i10]).asSubclass(zzxa.class).getDeclaredConstructor(null).newInstance(null);
            } catch (Throwable unused) {
            }
            if (zzxbVar != null) {
                break;
            } else {
                i10++;
            }
        }
        zzb = zzxbVar;
    }

    public static StackTraceElement zza(Class cls, int i10) {
        zzwx.zza(cls, "target");
        return zzb.zza(cls, 2);
    }

    public static StackTraceElement[] zzb(Class cls, int i10, int i11) {
        if (i10 > 0 || i10 == -1) {
            return zzb.zzb(cls, i10, 2);
        }
        throw new IllegalArgumentException("invalid maximum depth: 0");
    }
}